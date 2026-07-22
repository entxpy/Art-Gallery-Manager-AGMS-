package utils;




public class StandardVisitor extends ArtGalleryVisitor {
    public StandardVisitor(int visitorId, String fullName, String gender, String contactNumber, 
                         String registrationDate) {
        super(visitorId, fullName, gender, contactNumber, registrationDate, 1000, "Standard");
    }

    public String buyProduct(String artworkName, double artworkPrice) { // Logic for product purchase
        this.artworkName = artworkName;
        this.artworkPrice = artworkPrice;
        isBought = true;
        buyCount = buyCount + 1;
        discountAmount = calculateDiscount();
        finalPrice = artworkPrice - discountAmount;
        rewardPoints = rewardPoints + calculateRewardPoint();
        return "Bought " + artworkName + " for $" + finalPrice;
    }
    
     public double calculateRewardPoint() { // Reward Point Calculation
        if (isBought == true) {
            return artworkPrice * 0.05; 
        }
        return 0;
    }
    
    public double calculateDiscount() { // Discount Calculator for Standard Visitors
        if (isBought == true) {
            return artworkPrice * 0.10; 
        }
        return 0;
    }

    public String cancelProduct(String artworkName, String cancellationReason) {  //Cancel Purchase Logic
        if (isBought == true && cancelCount < cancelLimit) {
            this.cancellationReason = cancellationReason;
            cancelCount = cancelCount + 1;
            refundableAmount = finalPrice * 0.90; 
            isBought = false;
            rewardPoints = rewardPoints - calculateRewardPoint();
            return "Cancelled " + artworkName + ". Refund: $" + refundableAmount;
        }
        return "Cannot cancel. No purchase or too many cancels.";
    }

    public void generateBill() {  // Bill Generation
        if (isBought == true) {
            System.out.println("Bill for Standard Visitor");
            System.out.println("Artwork: " + artworkName);
            System.out.println("Price: $" + artworkPrice);
            System.out.println("Discount amount: $" + discountAmount);
            System.out.println("Final Price: $" + finalPrice);
        } else {
            System.out.println("Empty");
        }
    }
    
   public void checkDiscountUpgrade() {
    if (visitCount >= 5) {
        System.out.println("Eligible for upgrade!");
    } else {
        System.out.println("Not eligible for upgrade.");
    }
}
}
