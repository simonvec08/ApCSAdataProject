/*1. Choose a publicly available dataset that is not AI-generated. You can find these on Kaggle.com and other sites. I uploaded a couple of datasets to Google Classroom in case you aren't able to find one on your own. Your dataset must not be the same as anyone else in the class.
When you find your dataset, fill out this form: https://docs.google.com/forms/d/e/1FAIpQLSf8yyC-9umrXFQErLkX7SY5UDmaAc2Rgo04LHluAe6KAK6Tyg/viewform?usp=header
2. Upload your text file (hopefully CSV formatted) to this JuiceMind assignment. Click the file folder, then the 3 dots, then Upload file, as shown below.
3. You will be writing a class to represent the data in each row of your data table. For example, if you were using the pokemon.csv file from our practice exercises, you would store each line's information as private data in a class called Pokemon. Your first task is to consider the principles of object-oriented programming and identify what your class will be called, and how it will behave.
4. Look at the columns of the dataset you have chosen to decide on the name and type for at least 3 attributes of your class. 
5. In a separate .java file (not in Main), design a class for the data that you have chosen. Write a constructor that takes in these attributes as parameters and saves them into instance variables. You may need to add some getters and a toString method as well. To add a .java file, click the file+ icon and type a name as shown:
6. In your main method (in Main.java), declare an array of your class type. This array must store objects, and have the correct length. Don’t forget to include an error handling statement in your main method header.
7. Read in the data from the file. Inside a loop, split each line into its attributes and create an object for your class using its constructor. Add each object to your array. Don’t forget to import the necessary libraries into Main.java: java.io.* and java.util.*
8. Do at least 2 interesting things with the data in your array using loops. For example, you could find the maximum or minimum value of an attribute or print out all the objects that have the same attribute value. 
Level 4 Requirement: 
Write a console interface for your program, allowing a user to type in search queries. Your program must accept more than 1 attribute as an input, 
then return relevant data from all objects that match the user's query. (This is similar to the Level 4 task in the Pokemon practice assignment.)*/
import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) throws FileNotFoundException{
    File dowJonesData = new File("C:\\_dev\\AP_CS_8\\dow_jones_index.csv");
    Scanner scan = new Scanner(dowJonesData);
    //6
    ArrayList<stockData> stockArray = new ArrayList<stockData>();
    //7
    String [] tmpArray;
    scan.nextLine();
    while (scan.hasNextLine()){
      String tmpStr = scan.nextLine();
      tmpArray = tmpStr.split(",");
      stockArray.add(new stockData(tmpArray ));
    }


    //8.1
    //find the minimum and maximmum price off each company during the period of stock data
    double max = 0.0;
    double min = Double.MAX_VALUE;
    ArrayList <String> tList = new ArrayList<>();
    for (stockData entry : stockArray){
      String symbol = entry.getStock();
      if (!tList.contains(symbol)){
        tList.add(symbol);
      }
    }
    boolean found = false;
    Scanner myScanner = new Scanner(System.in);
    System.out.println("These are the provided stocks" + tList);
    System.out.print("Choose a stock from above to find the minimum and maximum prices reached: ");
    String myStock = myScanner.nextLine();
    for (int lcv = 0; lcv < tList.size(); lcv ++){
      if (tList.get(lcv).equals(myStock)){
        found = true;
      }
    }
    if(!found){
      System.out.println("Could not find inputted stock");
    }
    else{
    for(int lcv = 0; lcv < stockArray.size(); lcv ++){
      if (stockArray.get(lcv).getStock().equals(myStock)){
        if (stockArray.get(lcv).getLow() < min){
          min = stockArray.get(lcv).getLow();
        } 
        if (stockArray.get(lcv).getHigh() > max){
          max = stockArray.get(lcv).getHigh();
        }
      }
    }
    System.out.println("maximum price reached is: " + max);
    System.out.println("minimum price reached is: " + min);
//8.2
    ArrayList<Double> stockVolumes = new ArrayList<Double>();
    ArrayList<String> stocks = new ArrayList<String>();


    for (int lcv = 0; lcv < stockArray.size(); lcv ++){
      String currentStock = stockArray.get(lcv).getStock();
      double currentVolume = stockArray.get(lcv).getVolume();


      boolean ffound = false;
      for (int i = 0; i < stocks.size(); i ++){
        if(currentStock.equals(stocks.get(i))){
          ffound = true;
          currentVolume += stockVolumes.get(i);
          stockVolumes.set(i, currentVolume);
          break;
        }
      }
      if(!ffound){
        stocks.add(currentStock);
        stockVolumes.add(currentVolume);
      }
    }    
    int i = 0;
    for(int x = 0; x < stockVolumes.size(); x ++){
      if(stockVolumes.get(i) < stockVolumes.get(x)){
        i = x;
      }
    }
      
    System.out.println("The most actively traded stock was " + stocks.get(i));






    //level 4(search query)
    Scanner myScan = new Scanner(System.in);


    System.out.println();
    System.out.println("Here are available stocks" + tList);
    System.out.print("Enter what you want to search [stock (or ALL) property(volume,open,high,low,close) function(<>=) value]: ");
    String [] myAttribute = myScan.nextLine().split(" ");
    if (myAttribute.length == 4){
      String searchStock= myAttribute[0];
      String searchAttribute = myAttribute[1];
      String searchFunc = myAttribute[2];
      double searchVal = 0.0;
      boolean invalid = false;
      try {
        searchVal = Double.parseDouble(myAttribute[3]);        
      } catch (NumberFormatException e) {
          System.out.println("invalid value");
          invalid = true;
      }
      
      if(!invalid){
        double currVal=0;

        for (int lcv = 0; lcv < stockArray.size(); lcv++){
          stockData currData = stockArray.get(lcv);
          boolean tmpfound = false; 
          if(currData.getStock().equals(searchStock) || searchStock.equals("ALL")){
            if (searchAttribute.equals("volume"))
            {
              currVal = currData.getVolume();
            }else
            if (searchAttribute.equals("open")){
              currVal = currData.getOpen();
            }else
            if (searchAttribute.equals("high"))
            {
              currVal = currData.getHigh();
            }else
            if (searchAttribute.equals("low")){
              currVal = currData.getLow();
            }else
            if (searchAttribute.equals("close")){
              currVal = currData.getClose();
            }else
            {
              System.out.println(String.format( "can't find property.."));
              break;
            }
            if (searchFunc.equals(">"))
            {
                tmpfound = currVal > searchVal;
            }
            else if (searchFunc.equals("="))
            {
                tmpfound = currVal == searchVal;
            }
            else if (searchFunc.equals("<"))
            {
                tmpfound = currVal < searchVal;
            }
            else{
              System.out.println(String.format( "can't find function.."));
              break;
            }

            if (tmpfound){
              System.out.println(String.format( "%5s %10s %10.2f",currData.getStock() ,   currData.getDate() ,  currVal) );
            }
          }
          else{
            System.out.println(String.format( "can't find stock.."));
              break;
          }
        }
      }
    }else
    {
      System.out.println("invalid number of arguments");
    }
  }
}
}