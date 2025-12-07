package obs;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test3 {
    public static void main(String[] args) {
        Button button = new Button("OK");
       /* button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("..........................");
            }
        });*/
        //puisque c'est une interface qui contient une seul methode on peut mettre l'expression lamnda
        button.addActionListener((e)-> {
                    System.out.println("........................");
                }
                );
    }
}
