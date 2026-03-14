
package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="invoice")
public class Invoice {

    @Id
    private int id;
    private String name;
    private String date;
    private String status;
    private double amount;

    public Invoice(){}

    public Invoice(int id,String name,String date,String status,double amount){
        this.id=id;
        this.name=name;
        this.date=date;
        this.status=status;
        this.amount=amount;
    }

    public int getId(){return id;}
    public void setId(int id){this.id=id;}

    public String getName(){return name;}
    public void setName(String name){this.name=name;}

    public String getDate(){return date;}
    public void setDate(String date){this.date=date;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}

    public double getAmount(){return amount;}
    public void setAmount(double amount){this.amount=amount;}
}
