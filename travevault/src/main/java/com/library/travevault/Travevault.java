/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.library.travevault;

import dashboard.Main;
import java.awt.EventQueue;
import dashboard.MalwareFileUpload;

/**
 *
 * @author khan
 */
public class Travevault {

    public static void main(String[] args) {
//       EventQueue.invokeLater(() -> 
//       {new FileUpload().setVisible(true);
//       });

//         EventQueue.invokeLater(() -> {new Main().setVisible(true);});
            
            EventQueue.invokeLater(() -> {new MalwareFileUpload().setVisible(true);});
    }
}
