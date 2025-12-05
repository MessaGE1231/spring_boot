package me.smorodin.lesson.pojo;

public class UserBody {
    private String name;
    private int numberPhone;
    private String adress;







    public int getNum() {
        return numberPhone;
    }


    public String getAdress() {return adress;}

    public void setAdress(String adress) {this.adress = adress;}


    public String getName() {
        return name;
    }

    public void setNum(int number) {
        this.numberPhone = number;
    }

    public void setName(String name) {
        this.name = name;
    }
}
