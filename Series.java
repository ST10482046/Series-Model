/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesmodel;

/**
 *
 * @author School work
 */
import java.util.*;
// Class used to store all w code for application
public class Series {
    //Declarations
    public static int SeriesID;
    public static String SeriesName;
    public static  int SeriesAge;
    public static int SeriesNumberOfEpisodes;
    public static ArrayList<Declarations> array = new ArrayList<>();
     
    // Allows you to capture the seriess information
    public static Declarations CaptureSeries(){
        //boolean to run loop
        boolean loop = true;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the series id: ");
        SeriesID = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter series name: ");
        SeriesName = scanner.nextLine();
        while(loop){
        try{
        System.out.print("Enter the series age restriction: ");
        SeriesAge =Integer.parseInt(scanner.nextLine());

        while(loop){
        // Only allows ages between 2 and 18
        if(SeriesAge<2 || SeriesAge > 18 ){
            System.out.println("You have entered a incorrect series age!!!");
            System.out.print("Please re-enter the series age >>");
            SeriesAge =Integer.parseInt(scanner.nextLine());
        }
        else{
        loop = false;
        }
        
        }
        //Catches wrong format 
        }catch(NumberFormatException e){
            System.out.println("Wrong number format");
        
        
        }}
        
        
        
        System.out.print ("Enter the number of episodes for "+ SeriesName + ": ");
        SeriesNumberOfEpisodes = Integer.parseInt(scanner.nextLine());
        
        Declarations declarations = new Declarations(SeriesID,SeriesName,SeriesAge,SeriesNumberOfEpisodes);
        array.add(declarations);
        System.out.println("The series details have beeen successfully saved.");
    
    return declarations;
    
    }
    
    //Allows you to look up a series
    public static void SearchSeries(){
    Scanner scanner = new Scanner(System.in);
    int IDtoSearch;
    //only runs if array not empty
    if(!array.isEmpty()){
        System.out.print("Enter the series id to search: ");
        IDtoSearch =  Integer.parseInt(scanner.nextLine());
        
        System.out.println("------------------------------------------------");
        
        for(Declarations declarations: array){
        
        if( IDtoSearch == declarations.getSeriesID()){
        
            System.out.println("SERIES ID: " + declarations.getSeriesID());
            System.out.println("SERIES NAME " + declarations.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION:"+ declarations.getSeriesAge());
            System.out.println("SERIES NUMBER OF EPISODES: "+ declarations.getSeriesNumberOfEpisodes());
            
       System.out.println("------------------------------------------------");
       
        }else{
            
            System.out.println("Series with Series Id: "+IDtoSearch +" was not found!" );
            
        System.out.println("------------------------------------------------");
        }
      
        
        }
    }else{
        System.out.println("------------------------------------------------");
        
        System.out.println("There are currently no saved series.");
        
        System.out.println("------------------------------------------------");
    
    
            }
      
    }
    
    //Changes recorded series information
    public static void UpdateSeries(){
    Scanner scanner = new Scanner(System.in);
    int IDtoSearch;
    //only runs if array is not empty
    if(!array.isEmpty()){
        System.out.print("Enter the series id to update: ");
        IDtoSearch =  Integer.parseInt(scanner.nextLine());
        
        
        //search function
        for(int i = 0 ; i< array.size();i++){
        boolean loop = true;
        if( IDtoSearch == array.get(i).getSeriesID()){
            String SeriesName2;
            int SeriesAge2;
            int SeriesNumberOfEpisodes2;
            
          SeriesID =IDtoSearch;   
            
        System.out.print("Enter series name: ");
        SeriesName2 = scanner.nextLine();
        
        array.get(i).setSeriesName(SeriesName2);
        
        System.out.print("Enter the series age restriction: ");
        SeriesAge2 =Integer.parseInt(scanner.nextLine());
        
        while(loop){
        //Checks if age is out of range
        if(SeriesAge2<2 || SeriesAge2 > 18 ){
            System.out.println("You have entered a incorrect series age!!!");
            System.out.print("Please re-enter the series age >>");
            SeriesAge2 =Integer.parseInt(scanner.nextLine());
        }
        else{
        loop = false;
        }
        
        }
        
        array.get(i).setSeriesAge(SeriesAge2);
        
        System.out.print ("Enter the number of episodes for "+ SeriesName2 + ": ");
        SeriesNumberOfEpisodes2 = Integer.parseInt(scanner.nextLine());
         array.get(i).setSeriesNumberOfEpisodes(SeriesNumberOfEpisodes2);
            
        
       
       
        }else{
            
            System.out.println("Series with Series Id: "+IDtoSearch +" was not found!" );
            
        
        }
    
    
    
        }
    }else{
    System.out.println("There are currently no saved series.");
    }
    
    }
    
    
    
    //Deletes recorded series
    public static void DeleteSeries(){
        Scanner scanner = new Scanner(System.in);
        
         //Runs if loop not empty
         if(!array.isEmpty()){
         System.out.print("Enter the series id to delete: ");
         int IDtoDelete = Integer.parseInt(scanner.nextLine());
         
             System.out.print("Are you sure want to delete series "+IDtoDelete+ " from the system? Yes (y) to delete: " );
             char yToDelete = scanner.nextLine().charAt(0);
         //Ensures that the case doesnt matter
         if(yToDelete == 'y'|| yToDelete == 'Y' ){
         for(int i = 0; i < array.size();i++){
         
         if(IDtoDelete == array.get(i).getSeriesID()){
             //Delete the series at specific interval
         array.remove(i);
             System.out.println("------------------------------------------------");
             System.out.println("Sereies with Series Id: "+IDtoDelete + " Was deleted!");
             System.out.println("------------------------------------------------");
         
         }else{
             System.out.println("------------------------------------------------");
             System.out.println("Series with Series Id: "+IDtoDelete +" Was not found!" );
             System.out.println("------------------------------------------------");
         }
         
         }
         
         
         
         
         
         }else{
             System.out.println("Series "+IDtoDelete +" was not deleted ");
         
         
         }
         
         
         
         
         
         
         }else{
             System.out.println("There are currently no saved series.");
         
         
         
         
         
         }
    
    
    
    
    }
    //Prints everything in the array
    public static void SeriesReport(){
    if(!array.isEmpty()){
    for(int i = 0;i< array.size();i++){
    
    int count = i+1;
    
    
        System.out.println("Series "+ count);
        
        System.out.println("------------------------------------------------");
        System.out.println("SERIES ID: " + array.get(i).getSeriesID());
        System.out.println("SERIES NAME: "+ array.get(i).getSeriesName());
        System.out.println("SERIES AGE RESTRICTION: "+ array.get(i).getSeriesAge());
        System.out.println("NUMBER OF EPISODES: "+ array.get(i).getSeriesNumberOfEpisodes());
        System.out.println("------------------------------------------------");
    }
    
    
    
    }else{
    
     System.out.println("There are currently no saved series.");
    
    
    
    }
    
    
    }
    //Exits application
    public static void ExitSeriesApplication(){
    System.exit(0);
    
    }
    
}
//Baeldung, 2021. JUnit 5 Basics. [online] Available at: https://www.baeldung.com/junit-5[Accessed 4 September 2025].
//GeeksforGeeks, 2023. JUnit Tutorial. [online] Available at: https://www.geeksforgeeks.org/junit-tutorial/[Accessed 4 September 2025] 
 