package demo.uz.controller;

import demo.uz.conteiner.ComponentContainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import static demo.uz.conteiner.ComponentContainer.*;
@Controller
public class StudentController {
    @Autowired
    private ComponentContainer componentContainer;

    public void start() {
        boolean loop = true;
        while (loop){
            showMain();
            int action = getAction();
            switch (action){
                case 1:

                    break;
                case 2:
                    ///
                    break;
                case 3:
                    //
                    break;
                case 4:
                    //
                    break;
                case 5:
                    //
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" not Enter local bre !");
            }
        }
    }

    public void  showMain(){
        System.out.println("***Student Book***");
        System.out.println("1. Book List ");
        System.out.println("2. Search ");
        System.out.println("3. Take book ");
        System.out.println("4.Return bok ");
        System.out.println("5.Books and hand ");
        System.out.println("Take book history ");
        System.out.println("0. Exit");
    }

    public  int  getAction(){
        System.out.print("Enter Action");
        return componentContainer.getScannerNumber().nextInt();

    }

    public void setComponentContainer(ComponentContainer componentContainer) {
        this.componentContainer = componentContainer;
    }
}
