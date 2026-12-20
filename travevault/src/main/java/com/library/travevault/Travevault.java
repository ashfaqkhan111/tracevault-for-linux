/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.library.travevault;

import dashboard.FileUpload;
import java.awt.EventQueue;

/**
 *
 * @author khan
 */
public class Travevault {

    public static void main(String[] args) {
       EventQueue.invokeLater(() -> 
       {new FileUpload().setVisible(true);
       });
    }
}
