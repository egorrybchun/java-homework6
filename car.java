public class car {
    public int id;
    public String brend;
    public String model;
    public int year;
    public String color;
    public int price;
    public String registrationnumber;

    public car(int id, String brend, String model, int year, String color, int price, String registrationnumber){
    this.id = id;
    this.brend = brend;
    this.model = model;
    this.year = year;
    this.color = color;
    this.price = price;
    this.registrationnumber = registrationnumber;
    }
    public int getid() { return id; }
    public void setid(int id) { this.id = id; }

    public String getbrend() { return brend; }
    public void setbrand(String brend) { this.brend = brend; }

    public String getmodel() { return model; }
    public void setmodel(String model) { this.model = model; }

    public int getyear() { return year; }
    public void setyear(int year) { this.year = year; }

    public String getcolor() { return color; }
    public void setcolor(String color) { this.color = color; }

    public int getprice() { return price; }
    public void setprice(int price) { this.price = price; }

    public String getregistrationnumber() { return registrationnumber; }
    public void setregistrationnumber(String registrationnumber) { this.registrationnumber = registrationnumber; }
}


