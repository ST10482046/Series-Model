/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesmodel;

/**
 *
 * @author School work
 */
import static com.mycompany.seriesmodel.Series.array;
import java.util.*;

public class SeriesModel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("LATEST SERIES - 2025");
        System.out.println("********************************");
        while(true){
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        int launchMenu = Integer.parseInt(scanner.nextLine());
        
        if(launchMenu == 1){
            
            System.out.println();
            //Menu items
            System.out.println("Please select one of the following menu items: " );
            System.out.println("(1) Captue a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit Application.");
            
            System.out.print("Enter your choice: ");
            int MainMenu = Integer.parseInt(scanner.nextLine());
                System.out.println();
                //Runs according to mainmenu integer
            switch(MainMenu){
                case 1: Series.CaptureSeries();
                break;
                case 2: Series.SearchSeries();
                break;
                case 3: Series.UpdateSeries();
                break;
                case 4: Series.DeleteSeries();
                break;
                case 5: Series.SeriesReport();
                break;
                case 6: Series.ExitSeriesApplication();
            
            
            }
        
        
        
        }else{
        
        Series.ExitSeriesApplication();
        
        }}
    }
}
