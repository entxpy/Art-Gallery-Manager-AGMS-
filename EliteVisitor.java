package utils;

public class EliteVisitor extends ArtGalleryVisitor {
    public EliteVisitor(int visitorId, String fullName, String gender, String contactNumber,String registrationDate) {

        super(visitorId, fullName, gender, contactNumber, registrationDate, 2000, "Elite");
    }

    public double calculateDiscount() { // Discount Calculator for Elite Visitors
        if (isBought == true) {
            return artworkPrice * 0.20;
        }
        return 0;
    }

    public String buyProduct(String artworkName, double artworkPrice) { // Logic for product purchase
        this.artworkName = artworkName;
        this.artworkPrice = artworkPrice;
        isBought = true;
        buyCount = buyCount + 1;
        finalPrice = artworkPrice - discountAmount;
        discountAmount = calculateDiscount();
        rewardPoints = rewardPoints + calculateRewardPoint();
        return "Bought " + artworkName + " for $" + finalPrice;
    }
    
    public double calculateRewardPoint() { // Reward Point Calculation
        if (isBought == true) {
            return artworkPrice * 0.10; 
        }
        return 0;
    }

    public String cancelProduct(String artworkName, String cancellationReason) { // Cancel Purchase Logic
        if (isBought == true && cancelCount < cancelLimit) {
            this.cancellationReason = cancellationReason;
            cancelCount = cancelCount + 1;
            refundableAmount = finalPrice * 0.95; 
            isBought = false;
            rewardPoints = rewardPoints - calculateRewardPoint();
            return "Cancelled " + artworkName + ". Refund: $" + refundableAmount;
        }
        return "Cannot cancel. No purchase or too many cancels.";
    }

    public void generateBill() { // Bill Generation
        if (isBought == true) {
            System.out.println("Bill for Elite Visitor");
            System.out.println("Artwork: " + artworkName);
            System.out.println("Price: $" + artworkPrice);
            System.out.println("Discount: $" + discountAmount);
            System.out.println("Final Price: $" + finalPrice);
        } else {
            System.out.println("No purchase to show bill.");
        }
    }
    
    public void assignPersonalArtAdvisor() {
    System.out.println("Elite Advisor Assigned.");
}
}
