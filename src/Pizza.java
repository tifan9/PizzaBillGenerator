public class Pizza {
    private int price;
    private Boolean veg;
    private int extraCheesePrice = 1000;
    private int extraToppingsPrice = 1500;
    private int backPackPrice =200;
    private int basePizzaPrice;
    private Boolean isExtraCheeseAdded = false;
    private Boolean isExtraToppingsAdded = false;
    private Boolean isOptedForTakeAway = false;
    public Pizza(Boolean veg) {
        this.veg = veg;
        if (this.veg) {
            this.price = 3000;
        } else {
            this.price = 4000;
        }
        basePizzaPrice = this.price;
    }
    //
    public void addExtraCheese(){
        isExtraCheeseAdded = true;
        this.price += extraCheesePrice;

    }

    public void addExtraToppings(){
        isExtraToppingsAdded = true;
        this.price += extraToppingsPrice;

    }

    public void takeAway(){
        isOptedForTakeAway = true;
        this.price += backPackPrice;

    }
    public void getBill(){
        String bill = "";
        System.out.println("Pizza: " + basePizzaPrice);
        if(isExtraCheeseAdded){
            bill += "Extra Cheese added: " +extraCheesePrice+ "\n";
        }
        if(isExtraToppingsAdded){
            bill += "Extra Toppings added: " +extraToppingsPrice+ "\n";
        }
        if(isOptedForTakeAway){
            bill += "Take Away Added: " +backPackPrice+ "\n";
        }
        bill += "Bill: " +this.price + "\n";
        System.out.println(bill);
    }

}

