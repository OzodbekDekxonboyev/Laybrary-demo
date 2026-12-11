package demo.uz.conteiner;


import demo.uz.dto.Category;
import demo.uz.dto.Profile;
import java.util.Scanner;

public class ComponentContainer {

    private   Profile profile ;

    private   Category category;

    private   Scanner scannerNumber ;

    private   Scanner scannerTxt;

    public ComponentContainer() {

        this.scannerNumber = new Scanner(System.in);;
        this.scannerTxt = new Scanner(System.in);;
    }

    public Scanner getScannerNumber() {
        return scannerNumber;
    }

    public Scanner getScannerTxt() {
        return scannerTxt;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
