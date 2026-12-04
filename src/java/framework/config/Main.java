/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package framework.config;

/**
 *
 * @author aluno
 */
public class Main {
    public static void main(String[] args) {
        
        System.out.println ( AppConfig.getInstance().getConfig("database","url"));
        System.out.println ( AppConfig.getInstance().getConfig("settings","verbose"));
    }
}
