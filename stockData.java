
public class stockData{
  private int quarter;
  private String stock;
  private String date;
  private double open;
  private double high;
  private double low;
  private double close;
  private double volume;
  private double percent_change_price;
  private double percent_change_volume_over_last_wk;
  private double previous_weeks_volume;
  private double next_weeks_open;
  private double next_weeks_close;
  private double percent_change_next_weeks_price;
  private int days_to_next_dividend;
  private double percent_return_next_dividend;
  public stockData(String quarter,String stock,String date,String open,String high,String low,String close,String volume,String percent_change_price,String percent_change_volume_over_last_wk,String previous_weeks_volume,String next_weeks_open,String next_weeks_close,String percent_change_next_weeks_price,String days_to_next_dividend,String percent_return_next_dividend){
    
    this.quarter = Integer.parseInt(quarter);
    this.stock = stock;
    this.date = date;
    this.open = Double.parseDouble(open.replace("$",""));
    this.high = Double.parseDouble(high.replace("$",""));
    this.low = Double.parseDouble(low.replace("$",""));
    this.close = Double.parseDouble(close.replace("$",""));
    this.volume = Double.parseDouble(volume);
    this.percent_change_price = Double.parseDouble(percent_change_price);
    this.percent_change_volume_over_last_wk = Double.parseDouble(percent_change_volume_over_last_wk);
    this.previous_weeks_volume = Double.parseDouble(previous_weeks_volume);
    this.next_weeks_open = Double.parseDouble(next_weeks_open.replace("$",""));
    this.next_weeks_close = Double.parseDouble(next_weeks_close.replace("$",""));
    this.percent_change_next_weeks_price = Double.parseDouble(percent_change_next_weeks_price);
    this.days_to_next_dividend = Integer.parseInt(days_to_next_dividend);
    this.percent_return_next_dividend = Double.parseDouble(percent_return_next_dividend);
    
  }
  public stockData(String[] inputLine){
    
    this.quarter = Integer.parseInt(inputLine[0]);
    this.stock = inputLine[1];
    this.date = inputLine[2];
    this.open = Double.parseDouble(inputLine[3].replace("$",""));
    this.high = Double.parseDouble(inputLine[4].replace("$",""));
    this.low = Double.parseDouble(inputLine[5].replace("$",""));
    this.close = Double.parseDouble(inputLine[6].replace("$",""));
    this.volume = Double.parseDouble(inputLine[7]);
    this.percent_change_price = Double.parseDouble(inputLine[8]);

    if (inputLine[9].equals(""))
      this.percent_change_volume_over_last_wk = 0;
    else
      this.percent_change_volume_over_last_wk = Double.parseDouble(inputLine[9]);

    if (inputLine[10].equals(""))
      this.previous_weeks_volume = 0;
    else
      this.previous_weeks_volume = Double.parseDouble(inputLine[10]);

    this.next_weeks_open = Double.parseDouble(inputLine[11].replace("$",""));
    this.next_weeks_close = Double.parseDouble(inputLine[12].replace("$",""));
    this.percent_change_next_weeks_price = Double.parseDouble(inputLine[13]);
    this.days_to_next_dividend = Integer.parseInt(inputLine[14]);
    this.percent_return_next_dividend = Double.parseDouble(inputLine[15]);
    
  }
  public int getQuater(){
    return this.quarter;
  }
  public String getStock(){
    return this.stock;
  }
  public String getDate(){
    return this.date;
  }
  public double getOpen(){
    return this.open;
  }
  public double getHigh(){
    return this.high;
  }
  public double getLow(){
    return this.low;
  }
  public double getClose(){
    return this.close;
  }
  public double getVolume(){
    return this.volume;
  }
  public double getPercent_change_price(){
    return this.percent_change_price;
  }
  public double getPercent_change_volume_over_last_wk(){
    return this.percent_change_volume_over_last_wk;
  }
  public double getPrevious_weeks_volume(){
    return this.previous_weeks_volume;
  }
  public double getNext_weeks_open(){
    return this.next_weeks_open;
  }
  public double getNext_weeks_close(){
    return this.next_weeks_close;
  }
  public double getPercent_change_next_weeks_price(){
    return this.percent_change_next_weeks_price;
  }
  public int getDays_to_next_dividend(){
    return this.days_to_next_dividend;
  }
  public double getPercent_return_next_dividend(){
    return this.percent_return_next_dividend;
  }
  public String toString(){
    return this.quarter + " " + this.stock+ " " + this.date+ " " + this.open + " "+ this.high + " "+ this.low+ " " + this.close + " "+ this.volume + " "+ this.percent_change_price+ " "+ this.percent_change_volume_over_last_wk+ " "+ this.previous_weeks_volume+ " " + this.next_weeks_open + " "+ this.next_weeks_close + " "+ this.percent_change_next_weeks_price+ " " + this.days_to_next_dividend+ " " + this.percent_return_next_dividend;
  }
}