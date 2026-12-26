package demo.uz.desktop;

import demo.uz.dto.Book;
import demo.uz.dto.Category;
import demo.uz.dto.Profile;
import demo.uz.dto.TakenBook;
import demo.uz.enums.ProfileRole;
import demo.uz.enums.ProfileStatus;
import demo.uz.repository.ProfileRepository;
import demo.uz.repository.TableRepository;
import demo.uz.service.AuthService;
import demo.uz.service.BookService;
import demo.uz.service.CategoryService;
import demo.uz.service.InitService;
import demo.uz.service.TakenBookService;
import org.springframework.stereotype.Component;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Component
public class LibraryDesktopApp {
    private static final Color NAVY = new Color(21, 34, 56);
    private static final Color NAVY_LIGHT = new Color(34, 51, 78);
    private static final Color BLUE = new Color(53, 105, 190);
    private static final Color BLUE_DARK = new Color(38, 83, 158);
    private static final Color BACKGROUND = new Color(245, 247, 251);
    private static final Color SURFACE = Color.WHITE;
    private static final Color TEXT = new Color(38, 49, 67);
    private static final Color MUTED = new Color(117, 129, 148);
    private static final Color BORDER = new Color(228, 233, 241);
    private static final Color GREEN = new Color(42, 139, 103);
    private static final Color RED = new Color(190, 73, 79);

    private final TableRepository tableRepository;
    private final InitService initService;
    private final AuthService authService;
    private final BookService bookService;
    private final CategoryService categoryService;
    private final TakenBookService takenBookService;
    private final ProfileRepository profileRepository;

    private JFrame frame;
    private JPanel pageArea;
    private JPanel sidebar;
    private JLabel pageTitle;
    private JLabel userLabel;
    private Profile currentProfile;

    public LibraryDesktopApp(TableRepository tableRepository, InitService initService, AuthService authService,
                             BookService bookService, CategoryService categoryService,
                             TakenBookService takenBookService, ProfileRepository profileRepository) {
        this.tableRepository = tableRepository;
        this.initService = initService;
        this.authService = authService;
        this.bookService = bookService;
        this.categoryService = categoryService;
        this.takenBookService = takenBookService;
        this.profileRepository = profileRepository;
    }

    public void initialize() {
        tableRepository.createdTable();
        initService.initAdminFromEnvironment();
    }

    public void show(Runnable onClose) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> show(onClose));
            return;
        }
        configureLookAndFeel();
        frame = new JFrame("Kitobxona | Boshqaruv tizimi");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1040, 680));
        frame.setSize(1240, 800);
        frame.setLocationRelativeTo(null);
        frame.setContentPane(buildShell());
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent event) {
                onClose.run();
            }
        });
        frame.setVisible(true);
        navigate("home");
    }

    private JPanel buildShell() {
        JPanel shell = new JPanel(new BorderLayout());
        shell.setBackground(BACKGROUND);
        sidebar = buildSidebar();
        shell.add(sidebar, BorderLayout.WEST);

        JPanel workspace = new JPanel(new BorderLayout());
        workspace.setBackground(BACKGROUND);
        workspace.add(buildTopBar(), BorderLayout.NORTH);
        pageArea = new JPanel(new BorderLayout());
        pageArea.setBackground(BACKGROUND);
        pageArea.setBorder(new EmptyBorder(24, 28, 28, 28));
        workspace.add(pageArea, BorderLayout.CENTER);
        shell.add(workspace, BorderLayout.CENTER);
        return shell;
    }

    private JPanel buildSidebar() {
        JPanel panel = new JPanel();
        panel.setBackground(NAVY);
        panel.setPreferredSize(new Dimension(238, 0));
        panel.setBorder(new EmptyBorder(26, 16, 20, 16));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel brandMark = new JLabel("  K");
        brandMark.setOpaque(true);
        brandMark.setBackground(BLUE);
        brandMark.setForeground(Color.WHITE);
        brandMark.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brandMark.setPreferredSize(new Dimension(44, 44));
        brandMark.setMaximumSize(new Dimension(44, 44));
        brandMark.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        JLabel brand = new JLabel("  KITOBXONA");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Segoe UI", Font.BOLD, 17));
        JPanel brandRow = new JPanel(new BorderLayout());
        brandRow.setOpaque(false);
        brandRow.add(brandMark, BorderLayout.WEST);
        brandRow.add(brand, BorderLayout.CENTER);
        brandRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        panel.add(brandRow);
        panel.add(Box.createVerticalStrut(38));

        JLabel section = new JLabel("ASOSIY MENYU");
        section.setForeground(new Color(148, 164, 188));
        section.setFont(new Font("Segoe UI", Font.BOLD, 10));
        section.setBorder(new EmptyBorder(0, 10, 10, 0));
        section.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        panel.add(section);
        addNav(panel, "home", "01   Bosh sahifa");
        addNav(panel, "catalog", "02   Kitoblar katalogi");
        if (currentProfile != null) {
            if (currentProfile.getRole() == ProfileRole.STUDENT) {
                addNav(panel, "loans", "03   Mening kitoblarim");
            } else {
                addNav(panel, "loans", "03   Kitob berishlar");
                addNav(panel, "users", "04   Foydalanuvchilar");
                addNav(panel, "manage", "05   Katalog boshqaruvi");
                addNav(panel, "reports", "06   Hisobotlar");
            }
        }
        panel.add(Box.createVerticalGlue());

        if (currentProfile == null) {
            JButton login = button("Tizimga kirish", BLUE);
            login.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            login.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            login.addActionListener(event -> showLoginDialog());
            panel.add(login);
            panel.add(Box.createVerticalStrut(9));
            JButton register = sidebarButton("Talaba bo'lib ro'yxatdan o'tish");
            register.addActionListener(event -> showRegistrationDialog());
            panel.add(register);
        } else {
            JPanel profileBox = new JPanel();
            profileBox.setOpaque(true);
            profileBox.setBackground(NAVY_LIGHT);
            profileBox.setBorder(new EmptyBorder(12, 12, 12, 12));
            profileBox.setLayout(new BoxLayout(profileBox, BoxLayout.Y_AXIS));
            JLabel name = new JLabel(currentProfile.getName() + " " + currentProfile.getSurname());
            name.setForeground(Color.WHITE);
            name.setFont(new Font("Segoe UI", Font.BOLD, 13));
            JLabel role = new JLabel(roleName(currentProfile.getRole()));
            role.setForeground(new Color(174, 190, 213));
            role.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            profileBox.add(name);
            profileBox.add(Box.createVerticalStrut(4));
            profileBox.add(role);
            profileBox.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            profileBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            panel.add(profileBox);
            panel.add(Box.createVerticalStrut(10));
            JButton logout = sidebarButton("Tizimdan chiqish");
            logout.addActionListener(event -> {
                currentProfile = null;
                replaceSidebar();
                navigate("home");
            });
            panel.add(logout);
        }
        return panel;
    }

    private void addNav(JPanel parent, String page, String text) {
        JButton nav = sidebarButton(text);
        nav.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        nav.addActionListener(event -> navigate(page));
        parent.add(nav);
        parent.add(Box.createVerticalStrut(5));
    }

    private JPanel buildTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(SURFACE);
        top.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                new EmptyBorder(18, 30, 18, 30)));
        pageTitle = new JLabel("Bosh sahifa");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        pageTitle.setForeground(TEXT);
        userLabel = new JLabel("Kutubxona boshqaruv tizimi");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLabel.setForeground(MUTED);
        top.add(pageTitle, BorderLayout.WEST);
        top.add(userLabel, BorderLayout.EAST);
        return top;
    }

    private void navigate(String page) {
        String title = switch (page) {
            case "catalog" -> "Kitoblar katalogi";
            case "loans" -> currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT
                    ? "Mening kitoblarim" : "Kitob berishlar";
            case "users" -> "Foydalanuvchilar";
            case "manage" -> "Katalog boshqaruvi";
            case "reports" -> "Hisobotlar";
            default -> "Bosh sahifa";
        };
        pageTitle.setText(title);
        userLabel.setText(currentProfile == null ? "Mehmon rejimi" : "Xush kelibsiz, " + currentProfile.getName());
        pageArea.removeAll();
        JPanel view = switch (page) {
            case "catalog" -> buildCatalogPage();
            case "loans" -> buildLoansPage();
            case "users" -> buildUsersPage();
            case "manage" -> buildManagementPage();
            case "reports" -> buildReportsPage();
            default -> buildHomePage();
        };
        pageArea.add(view, BorderLayout.CENTER);
        pageArea.revalidate();
        pageArea.repaint();
    }

    private JPanel buildHomePage() {
        JPanel page = verticalPage();
        JPanel hero = new JPanel(new BorderLayout(24, 12));
        hero.setBackground(SURFACE);
        hero.setBorder(new EmptyBorder(30, 34, 30, 34));
        JLabel title = new JLabel(currentProfile == null
                ? "Bilim sari yana bir qadam." : "Xush kelibsiz, " + currentProfile.getName() + "!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(TEXT);
        JLabel subtitle = new JLabel("Sevimli kitobingizni toping, o'qing va yangi bilimlar kashf eting.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);
        JPanel copy = new JPanel();
        copy.setOpaque(false);
        copy.setLayout(new BoxLayout(copy, BoxLayout.Y_AXIS));
        copy.add(title);
        copy.add(Box.createVerticalStrut(9));
        copy.add(subtitle);
        hero.add(copy, BorderLayout.CENTER);
        JButton explore = button("Katalogni ko'rish  →", BLUE);
        explore.addActionListener(event -> navigate("catalog"));
        hero.add(explore, BorderLayout.EAST);
        page.add(hero);
        page.add(Box.createVerticalStrut(22));

        JPanel statRow = new JPanel(new GridLayout(1, 4, 16, 0));
        statRow.setOpaque(false);
        JLabel[] values = new JLabel[4];
        String[] labels = {"Faol kitoblar", "Kategoriyalar", "Berilgan kitoblar", "Talabalar"};
        for (int i = 0; i < labels.length; i++) {
            JPanel card = statCard(labels[i]);
            values[i] = (JLabel) card.getClientProperty("valueLabel");
            statRow.add(card);
        }
        page.add(statRow);
        page.add(Box.createVerticalStrut(22));

        JPanel note = new JPanel(new BorderLayout());
        note.setBackground(new Color(234, 241, 252));
        note.setBorder(new EmptyBorder(20, 24, 20, 24));
        JLabel noteTitle = new JLabel("Kutubxonangiz doimo yoningizda");
        noteTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        noteTitle.setForeground(BLUE_DARK);
        JLabel noteText = new JLabel("Kitoblarni nomi yoki muallifi bo'yicha izlang va mavjud nusxalarni ko'ring.");
        noteText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        noteText.setForeground(TEXT);
        JPanel noteCopy = new JPanel();
        noteCopy.setOpaque(false);
        noteCopy.setLayout(new BoxLayout(noteCopy, BoxLayout.Y_AXIS));
        noteCopy.add(noteTitle);
        noteCopy.add(Box.createVerticalStrut(7));
        noteCopy.add(noteText);
        note.add(noteCopy, BorderLayout.CENTER);
        page.add(note);

        load(() -> new int[]{bookService.getAll().size(), categoryService.getAll().size(),
                        takenBookService.activeLoans().size(), profileRepository.listByRole(ProfileRole.STUDENT).size()},
                stats -> {
                    for (int i = 0; i < values.length; i++) {
                        values[i].setText(String.valueOf(stats[i]));
                    }
                });
        return page;
    }

    private JPanel statCard(String title) {
        JPanel card = new JPanel();
        card.setBackground(SURFACE);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(18, 20, 18, 20)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        JLabel value = new JLabel("—");
        value.setFont(new Font("Segoe UI", Font.BOLD, 28));
        value.setForeground(BLUE_DARK);
        JLabel caption = new JLabel(title);
        caption.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        caption.setForeground(MUTED);
        card.add(value);
        card.add(Box.createVerticalStrut(6));
        card.add(caption);
        card.putClientProperty("valueLabel", value);
        return card;
    }

    private JPanel buildCatalogPage() {
        JPanel page = verticalPage();
        JPanel toolbar = new JPanel(new BorderLayout(12, 0));
        toolbar.setOpaque(false);
        JTextField search = textField("");
        search.setToolTipText("Kitob nomi yoki muallif bo'yicha izlash");
        toolbar.add(search, BorderLayout.CENTER);
        JButton searchButton = button("Qidirish", BLUE);
        toolbar.add(searchButton, BorderLayout.EAST);
        JTable table = createTable(new String[]{"ID", "Kitob nomi", "Muallif", "Kategoriya", "Nashr yili", "Muddat (kun)"});
        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.setLayout(new BoxLayout(actions, BoxLayout.X_AXIS));
        JButton borrow = button("Kitob olish", GREEN);
        JButton issue = button("Talabaga berish", GREEN);
        JButton add = button("+  Kitob qo'shish", BLUE);
        JButton edit = button("Tahrirlash", lightButtonColor());
        JButton delete = button("Katalogdan olib tashlash", RED);
        if (currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT) {
            actions.add(borrow);
        } else if (isStaffOrAdmin()) {
            actions.add(issue);
            actions.add(Box.createHorizontalStrut(8));
            actions.add(add);
            actions.add(Box.createHorizontalStrut(8));
            actions.add(edit);
            actions.add(Box.createHorizontalStrut(8));
            actions.add(delete);
        }
        page.add(toolbar);
        page.add(Box.createVerticalStrut(16));
        page.add(tablePanel(table));
        page.add(Box.createVerticalStrut(14));
        page.add(actions);

        Runnable refresh = () -> load(() -> search.getText().isBlank()
                        ? bookService.getAll() : bookService.search(search.getText()),
                books -> fillBooks(table, books));
        search.addActionListener(event -> refresh.run());
        searchButton.addActionListener(event -> refresh.run());
        borrow.addActionListener(event -> borrowSelected(table));
        issue.addActionListener(event -> issueSelected(table));
        add.addActionListener(event -> showBookEditor(null));
        edit.addActionListener(event -> {
            Integer id = selectedId(table);
            if (id != null) {
                load(() -> bookService.getById(id), book -> {
                    if (book == null) {
                        showMessage("Kitob topilmadi yoki katalogdan o'chirilgan.", JOptionPane.WARNING_MESSAGE);
                    } else {
                        showBookEditor(book);
                    }
                });
            }
        });
        delete.addActionListener(event -> {
            Integer id = selectedId(table);
            if (id != null && confirm("Ushbu kitob katalogdan olib tashlansinmi? Berish tarixi saqlanadi.")) {
                execute(() -> bookService.delete(id), "Kitob katalogdan olib tashlandi.", refresh);
            }
        });
        refresh.run();
        return page;
    }

    private JPanel buildLoansPage() {
        JPanel page = verticalPage();
        JTable table = createTable(new String[]{"ID", "Talaba", "F.I.Sh.", "Kitob", "Olgan sana", "Qaytarish", "Qaytargan", "Holat"});
        JPanel toolbar = new JPanel();
        toolbar.setOpaque(false);
        toolbar.setLayout(new BoxLayout(toolbar, BoxLayout.X_AXIS));
        JButton active = button(currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT
                ? "Faol kitoblar" : "Faol berishlar", BLUE);
        JButton history = button("Tarix", lightButtonColor());
        JButton overdue = button("Muddati o'tgan", lightButtonColor());
        JButton returnBook = button("Tanlangan kitobni qaytarish", GREEN);
        toolbar.add(active);
        toolbar.add(Box.createHorizontalStrut(8));
        toolbar.add(history);
        toolbar.add(Box.createHorizontalStrut(8));
        if (isStaffOrAdmin()) {
            toolbar.add(overdue);
            toolbar.add(Box.createHorizontalStrut(8));
            toolbar.add(returnBook);
        } else if (currentProfile != null) {
            toolbar.add(returnBook);
        }
        page.add(toolbar);
        page.add(Box.createVerticalStrut(16));
        page.add(tablePanel(table));

        Consumer<List<TakenBook>> display = loans -> fillLoans(table, loans);
        Runnable showActive = () -> load(() -> currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT
                ? takenBookService.activeForStudent(currentProfile.getId()) : takenBookService.activeLoans(), display);
        active.addActionListener(event -> showActive.run());
        history.addActionListener(event -> load(() -> currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT
                ? takenBookService.historyForStudent(currentProfile.getId()) : takenBookService.allHistory(), display));
        overdue.addActionListener(event -> load(() -> currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT
                ? takenBookService.overdueForStudent(currentProfile.getId()) : takenBookService.overdueLoans(), display));
        returnBook.addActionListener(event -> returnSelected(table, showActive));
        showActive.run();
        return page;
    }

    private JPanel buildUsersPage() {
        JPanel page = verticalPage();
        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setOpaque(false);
        JLabel description = mutedLabel(currentProfile != null && currentProfile.getRole() == ProfileRole.ADMIN
                ? "Foydalanuvchilar va hisob holatini boshqaring." : "Talabalar ro'yxati va hisob holati.");
        toolbar.add(description, BorderLayout.WEST);
        JButton addStaff = button("+  Xodim qo'shish", BLUE);
        if (currentProfile != null && currentProfile.getRole() == ProfileRole.ADMIN) {
            toolbar.add(addStaff, BorderLayout.EAST);
        }
        JTable table = createTable(new String[]{"ID", "Ism familiya", "Login", "Telefon", "Rol", "Holat"});
        JButton toggleStatus = button("Hisob holatini almashtirish", lightButtonColor());
        page.add(toolbar);
        page.add(Box.createVerticalStrut(16));
        page.add(tablePanel(table));
        page.add(Box.createVerticalStrut(14));
        page.add(toggleStatus);

        Runnable refresh = () -> load(() -> currentProfile != null && currentProfile.getRole() == ProfileRole.ADMIN
                        ? profileRepository.listAll() : profileRepository.listByRole(ProfileRole.STUDENT),
                profiles -> fillProfiles(table, profiles));
        addStaff.addActionListener(event -> showStaffDialog(refresh));
        toggleStatus.addActionListener(event -> {
            Integer id = selectedId(table);
            if (id == null) {
                return;
            }
            load(() -> profileRepository.getById(id), profile -> {
                if (profile == null) {
                    showMessage("Foydalanuvchi topilmadi.", JOptionPane.WARNING_MESSAGE);
                    refresh.run();
                    return;
                }
                if (currentProfile.getId().equals(profile.getId())) {
                    showMessage("O'zingizning hisobingizni bloklay olmaysiz.", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                ProfileStatus next = profile.getStatus() == ProfileStatus.ACTIVE ? ProfileStatus.BLOCK : ProfileStatus.ACTIVE;
                execute(() -> profileRepository.updateStatus(id, next) == 1,
                        next == ProfileStatus.ACTIVE ? "Hisob faollashtirildi." : "Hisob bloklandi.", refresh);
            });
        });
        refresh.run();
        return page;
    }

    private JPanel buildManagementPage() {
        JPanel page = verticalPage();
        JPanel intro = new JPanel(new BorderLayout());
        intro.setOpaque(false);
        intro.add(mutedLabel("Kategoriyalarni boshqaring. Kitoblarni katalog sahifasidan qo'shish va tahrirlash mumkin."),
                BorderLayout.WEST);
        JButton add = button("+  Kategoriya qo'shish", BLUE);
        intro.add(add, BorderLayout.EAST);
        JTable table = createTable(new String[]{"ID", "Kategoriya", "Yaratilgan sana"});
        JButton delete = button("Kategoriyani yashirish", RED);
        page.add(intro);
        page.add(Box.createVerticalStrut(16));
        page.add(tablePanel(table));
        page.add(Box.createVerticalStrut(14));
        page.add(delete);
        Runnable refresh = () -> load(categoryService::getAll, categories -> fillCategories(table, categories));
        add.addActionListener(event -> showCategoryDialog(refresh));
        delete.addActionListener(event -> {
            Integer id = selectedId(table);
            if (id != null && confirm("Kategoriya yashiriladi. Kitoblarning berish tarixi saqlanadi.")) {
                execute(() -> categoryService.delete(id), "Kategoriya yashirildi.", refresh);
            }
        });
        refresh.run();
        return page;
    }

    private JPanel buildReportsPage() {
        JPanel page = verticalPage();
        JPanel toolbar = new JPanel();
        toolbar.setOpaque(false);
        toolbar.setLayout(new BoxLayout(toolbar, BoxLayout.X_AXIS));
        JButton active = button("Faol berishlar", BLUE);
        JButton overdue = button("Muddati o'tgan", lightButtonColor());
        JButton history = button("Barcha tarix", lightButtonColor());
        JButton studentCounts = button("Talabalar statistikasi", lightButtonColor());
        toolbar.add(active);
        toolbar.add(Box.createHorizontalStrut(8));
        toolbar.add(overdue);
        toolbar.add(Box.createHorizontalStrut(8));
        toolbar.add(history);
        toolbar.add(Box.createHorizontalStrut(8));
        toolbar.add(studentCounts);
        JTable table = createTable(new String[]{"ID", "Talaba", "F.I.Sh.", "Kitob", "Olgan sana", "Qaytarish", "Qaytargan", "Holat"});
        page.add(toolbar);
        page.add(Box.createVerticalStrut(16));
        page.add(tablePanel(table));
        active.addActionListener(event -> load(takenBookService::activeLoans, loans -> fillLoans(table, loans)));
        overdue.addActionListener(event -> load(takenBookService::overdueLoans, loans -> fillLoans(table, loans)));
        history.addActionListener(event -> load(takenBookService::allHistory, loans -> fillLoans(table, loans)));
        studentCounts.addActionListener(event -> load(takenBookService::countByStudent, rows -> {
            DefaultTableModel model = modelOf(table);
            model.setColumnIdentifiers(new String[]{"Talaba ID", "F.I.Sh.", "Olingan kitoblar soni"});
            rows.forEach(row -> model.addRow(new Object[]{row.studentId(), row.studentName(), row.count()}));
        }));
        load(takenBookService::activeLoans, loans -> fillLoans(table, loans));
        return page;
    }

    private void showLoginDialog() {
        JTextField login = textField("");
        JPasswordField password = new JPasswordField();
        styleField(password);
        JPanel form = formPanel(new String[]{"Login", "Parol"}, new java.awt.Component[]{login, password});
        if (JOptionPane.showConfirmDialog(frame, form, "Tizimga kirish", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        String passwordValue = new String(password.getPassword());
        load(() -> authService.login(login.getText().trim(), passwordValue), profile -> {
            if (profile == null) {
                showMessage("Login yoki parol noto'g'ri, yoki hisob bloklangan.", JOptionPane.WARNING_MESSAGE);
                return;
            }
            currentProfile = profile;
            replaceSidebar();
            navigate("home");
        });
    }

    private void showRegistrationDialog() {
        JTextField name = textField("");
        JTextField surname = textField("");
        JTextField login = textField("");
        JPasswordField password = new JPasswordField();
        styleField(password);
        JTextField phone = textField("998");
        JPanel form = formPanel(new String[]{"Ism", "Familiya", "Login", "Parol", "Telefon (998XXXXXXXXX)"},
                new java.awt.Component[]{name, surname, login, password, phone});
        if (JOptionPane.showConfirmDialog(frame, form, "Talaba ro'yxatdan o'tishi", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        Profile profile = new Profile();
        profile.setName(name.getText());
        profile.setSurname(surname.getText());
        profile.setLogin(login.getText());
        profile.setPassword(new String(password.getPassword()));
        profile.setPhone(phone.getText());
        execute(() -> authService.registration(profile), "Ro'yxatdan o'tish muvaffaqiyatli.", () -> { });
    }

    private void showStaffDialog(Runnable refresh) {
        JTextField name = textField("");
        JTextField surname = textField("");
        JTextField login = textField("");
        JPasswordField password = new JPasswordField();
        styleField(password);
        JTextField phone = textField("998");
        JPanel form = formPanel(new String[]{"Ism", "Familiya", "Login", "Parol", "Telefon"},
                new java.awt.Component[]{name, surname, login, password, phone});
        if (JOptionPane.showConfirmDialog(frame, form, "Yangi xodim", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        Profile staff = new Profile();
        staff.setName(name.getText());
        staff.setSurname(surname.getText());
        staff.setLogin(login.getText());
        staff.setPassword(new String(password.getPassword()));
        staff.setPhone(phone.getText());
        execute(() -> authService.createStaff(currentProfile, staff), "Xodim hisobi yaratildi.", refresh);
    }

    private void showCategoryDialog(Runnable refresh) {
        JTextField title = textField("");
        JPanel form = formPanel(new String[]{"Kategoriya nomi"}, new java.awt.Component[]{title});
        if (JOptionPane.showConfirmDialog(frame, form, "Yangi kategoriya", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }
        Category category = new Category();
        category.setTitle(title.getText());
        execute(() -> categoryService.create(category), "Kategoriya muvaffaqiyatli qo'shildi.", refresh);
    }

    private void showBookEditor(Book book) {
        load(categoryService::getAll, categories -> {
            if (categories.isEmpty()) {
                showMessage("Avval kamida bitta kategoriya yarating.", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JTextField title = textField(book == null ? "" : book.getTitle());
            JTextField author = textField(book == null ? "" : book.getAuthor());
            JComboBox<CategoryChoice> category = new JComboBox<>();
            categories.forEach(item -> category.addItem(new CategoryChoice(item)));
            if (book != null) {
                for (int i = 0; i < category.getItemCount(); i++) {
                    if (category.getItemAt(i).category().getId().equals(book.getCategoryId())) {
                        category.setSelectedIndex(i);
                        break;
                    }
                }
            }
            JTextField publishDate = textField(book == null ? LocalDate.now().toString() : book.getPublishDate().toString());
            JTextField days = textField(book == null ? "14" : String.valueOf(book.getAvailableDay()));
            styleField(category);
            JPanel form = formPanel(new String[]{"Kitob nomi", "Muallif", "Kategoriya", "Nashr sanasi (YYYY-MM-DD)", "Berish muddati (kun)"},
                    new java.awt.Component[]{title, author, category, publishDate, days});
            String dialogTitle = book == null ? "Yangi kitob" : "Kitob ma'lumotlarini tahrirlash";
            if (JOptionPane.showConfirmDialog(frame, form, dialogTitle, JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
                return;
            }
            try {
                Book value = book == null ? new Book() : book;
                value.setTitle(title.getText());
                value.setAuthor(author.getText());
                value.setCategoryId(((CategoryChoice) category.getSelectedItem()).category().getId());
                value.setPublishDate(LocalDate.parse(publishDate.getText().trim()));
                value.setAvailableDay(Integer.parseInt(days.getText().trim()));
                if (book == null) {
                    execute(() -> bookService.add(value), "Kitob katalogga qo'shildi.", () -> navigate("catalog"));
                } else {
                    execute(() -> bookService.update(value), "Kitob ma'lumotlari saqlandi.", () -> navigate("catalog"));
                }
            } catch (DateTimeParseException | NumberFormatException exception) {
                showMessage("Nashr sanasi YYYY-MM-DD formatida, berish muddati esa butun son bo'lishi kerak.",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    private void borrowSelected(JTable table) {
        Integer bookId = selectedId(table);
        if (bookId != null && currentProfile != null) {
            execute(() -> takenBookService.borrow(currentProfile, currentProfile.getId(), bookId),
                    "Kitob sizga berildi.", () -> navigate("loans"));
        }
    }

    private void issueSelected(JTable table) {
        Integer bookId = selectedId(table);
        if (bookId == null) {
            return;
        }
        String input = JOptionPane.showInputDialog(frame, "Talaba ID raqamini kiriting:", "Talabaga kitob berish",
                JOptionPane.QUESTION_MESSAGE);
        if (input == null) {
            return;
        }
        try {
            Integer studentId = Integer.parseInt(input.trim());
            execute(() -> takenBookService.borrow(currentProfile, studentId, bookId),
                    "Kitob talabaga berildi.", () -> navigate("loans"));
        } catch (NumberFormatException exception) {
            showMessage("Talaba ID raqami butun son bo'lishi kerak.", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void returnSelected(JTable table, Runnable refresh) {
        Integer loanId = selectedId(table);
        if (loanId == null) {
            return;
        }
        if (currentProfile != null && currentProfile.getRole() == ProfileRole.STUDENT) {
            execute(() -> takenBookService.returnForStudent(currentProfile, loanId), "Kitob qaytarildi.", refresh);
        } else if (currentProfile != null) {
            execute(() -> takenBookService.returnByStaff(currentProfile, loanId), "Qaytarish qayd etildi.", refresh);
        }
    }

    private void replaceSidebar() {
        JPanel shell = (JPanel) frame.getContentPane();
        shell.remove(sidebar);
        sidebar = buildSidebar();
        shell.add(sidebar, BorderLayout.WEST);
        shell.revalidate();
        shell.repaint();
    }

    private void fillBooks(JTable table, List<Book> books) {
        DefaultTableModel model = modelOf(table);
        model.setRowCount(0);
        for (Book book : books) {
            model.addRow(new Object[]{book.getId(), book.getTitle(), book.getAuthor(), book.getCategory().getTitle(),
                    book.getPublishDate(), book.getAvailableDay()});
        }
    }

    private void fillLoans(JTable table, List<TakenBook> loans) {
        DefaultTableModel model = modelOf(table);
        model.setColumnIdentifiers(new String[]{"ID", "Talaba", "F.I.Sh.", "Kitob", "Olgan sana", "Qaytarish", "Qaytargan", "Holat"});
        model.setRowCount(0);
        for (TakenBook loan : loans) {
            model.addRow(new Object[]{loan.getId(), loan.getStudentId(), loan.getStudentName(), loan.getBookTitle(),
                    loan.getCreatedDate(), loan.getDueDate(), loan.getReturnedDate() == null ? "—" : loan.getReturnedDate(),
                    loan.getStatus()});
        }
    }

    private void fillProfiles(JTable table, List<Profile> profiles) {
        DefaultTableModel model = modelOf(table);
        model.setRowCount(0);
        for (Profile profile : profiles) {
            model.addRow(new Object[]{profile.getId(), profile.getName() + " " + profile.getSurname(), profile.getLogin(),
                    profile.getPhone(), roleName(profile.getRole()), profile.getStatus()});
        }
    }

    private void fillCategories(JTable table, List<Category> categories) {
        DefaultTableModel model = modelOf(table);
        model.setRowCount(0);
        categories.forEach(category -> model.addRow(new Object[]{category.getId(), category.getTitle(), category.getCreatedData()}));
    }

    private JPanel verticalPage() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        return panel;
    }

    private JTable createTable(String[] columns) {
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setSelectionBackground(new Color(225, 237, 255));
        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(MUTED);
        header.setBackground(new Color(248, 249, 252));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));
        return table;
    }

    private JPanel tablePanel(JTable table) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createLineBorder(BORDER));
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(800, 450));
        return panel;
    }

    private DefaultTableModel modelOf(JTable table) {
        return (DefaultTableModel) table.getModel();
    }

    private Integer selectedId(JTable table) {
        int selected = table.getSelectedRow();
        if (selected < 0) {
            showMessage("Avval jadvaldan yozuvni tanlang.", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }
        int row = table.convertRowIndexToModel(selected);
        return Integer.valueOf(String.valueOf(table.getModel().getValueAt(row, 0)));
    }

    private JPanel formPanel(String[] labels, java.awt.Component[] fields) {
        JPanel panel = new JPanel(new GridLayout(labels.length, 2, 12, 12));
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));
        panel.setBackground(SURFACE);
        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            label.setForeground(TEXT);
            panel.add(label);
            panel.add(fields[i]);
        }
        return panel;
    }

    private JTextField textField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        styleField(field);
        return field;
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT);
        field.setPreferredSize(new Dimension(250, 38));
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(7, 10, 7, 10)));
    }

    private void styleField(JComboBox<?> field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(250, 38));
    }

    private JButton button(String text, Color background) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(background.equals(lightButtonColor()) ? TEXT : Color.WHITE);
        button.setBackground(background);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 16, 11, 16));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    private JButton sidebarButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI());
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        button.setForeground(new Color(221, 229, 241));
        button.setBackground(NAVY);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 10, 11, 8));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent event) {
                button.setBackground(NAVY_LIGHT);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent event) {
                button.setBackground(NAVY);
            }
        });
        return button;
    }

    private Color lightButtonColor() {
        return new Color(232, 238, 247);
    }

    private JLabel mutedLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(MUTED);
        return label;
    }

    private boolean isStaffOrAdmin() {
        return currentProfile != null && (currentProfile.getRole() == ProfileRole.STAFF
                || currentProfile.getRole() == ProfileRole.ADMIN);
    }

    private String roleName(ProfileRole role) {
        return switch (role) {
            case STUDENT -> "Talaba";
            case STAFF -> "Xodim";
            case ADMIN -> "Administrator";
        };
    }

    private void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 12));
        }
    }

    private boolean confirm(String message) {
        return JOptionPane.showConfirmDialog(frame, message, "Tasdiqlash", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void showMessage(String message, int type) {
        JOptionPane.showMessageDialog(frame, message, "Kitobxona", type);
    }

    private void showError(Throwable error) {
        Throwable cause = error;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        String message = cause.getMessage();
        showMessage(message == null || message.isBlank() ? "Amalni bajarishda xatolik yuz berdi." : message,
                JOptionPane.ERROR_MESSAGE);
    }

    private <T> void load(Supplier<T> action, Consumer<T> success) {
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() {
                return action.get();
            }

            @Override
            protected void done() {
                try {
                    success.accept(get());
                } catch (Exception exception) {
                    showError(exception);
                }
            }
        }.execute();
    }

    private void execute(Supplier<Boolean> action, String successMessage, Runnable refresh) {
        load(action, success -> {
            if (Boolean.TRUE.equals(success)) {
                showMessage(successMessage, JOptionPane.INFORMATION_MESSAGE);
                refresh.run();
            } else {
                showMessage("Amal bajarilmadi. Kiritilgan ma'lumotlarni va hisob huquqlarini tekshiring.",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    private record CategoryChoice(Category category) {
        @Override
        public String toString() {
            return category.getTitle();
        }
    }
}