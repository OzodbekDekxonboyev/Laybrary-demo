package demo.uz.conteiner;


import demo.uz.dto.Category;
import demo.uz.dto.Profile;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ComponentContainer {

    @Autowired
    private   Profile profile ;

    @Autowired
    private   Category category;

    private   Scanner scannerNumber ;

    private   Scanner scannerTxt;
    @Autowired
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
