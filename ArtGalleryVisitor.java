package utils;

public abstract class ArtGalleryVisitor {
    
    //Attributes
    protected int visitorId;
    protected String fullName;
    protected String gender;
    protected String contactNumber;
    protected String registrationDate;
    protected double ticketCost;
    protected String ticketType;
    protected int visitCount;
    protected double rewardPoints;
    protected final int cancelLimit = 3;
    protected int cancelCount;
    protected String cancellationReason;
    protected double refundableAmount;
    protected boolean isActive;
    protected boolean isBought;
    protected int buyCount;
    protected double finalPrice;
    protected double discountAmount;
    protected String artworkName;
    protected double artworkPrice;

    public ArtGalleryVisitor(int visitorId, String fullName, String gender, String contactNumber, String registrationDate, double ticketCost, String ticketType) {
        this.visitorId = visitorId;
        this.fullName = fullName;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.registrationDate = registrationDate;
        this.ticketCost = ticketCost;
        this.ticketType = ticketType;
        this.visitCount = 0;
        this.rewardPoints = 0;
        this.cancelCount = 0;
        this.buyCount = 0;
        this.discountAmount = 0;
        this.finalPrice = 0;
        this.refundableAmount = 0;
        this.isActive = false;
        this.isBought = false;
        this.cancellationReason = "";
    }

    //Methods (Getters)
    public int getVisitorId() { 
        return visitorId; 
    }
    
    public String getFullName() { 
        return fullName; 
    }
    
    public String getGender() {
        return gender; 
    }
    
    public String getContactNumber() { 
        return contactNumber; 
    }
    
    public String getRegistrationDate() { 
        return registrationDate;
    }
    
    public double getTicketCost() { 
        return ticketCost;
    }
    
    public String getTicketType() { 
        return ticketType; 
    }
    
    public int getVisitCount() {
        return visitCount;
    }
    public double getRewardPoints() { 
        return rewardPoints; 
    }
    
    public int getCancelLimit() {
        return cancelLimit; 
    }
    
    public int getCancelCount() { 
        return cancelCount;
    }
    
    public String getCancellationReason() {
        return cancellationReason; 
    }
    
    public double getRefundableAmount() { 
        return refundableAmount; 
    }
    
    public boolean getIsActive() {
        return isActive;
    }
    
    public boolean getIsBought() {
        return isBought; 
    }
    
    public int getBuyCount() {
        return buyCount; 
    }
    
    public double getFinalPrice() {
        return finalPrice; 
    }
    
    public double getDiscountAmount() {
        return discountAmount; 
    }
    
    public String getArtworkName() {
        return artworkName; 
    }
    
    public double getArtworkPrice() {
        return artworkPrice; 
    }

    // Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

   //Method of logging activity
    public void logVisit() {
        visitCount++;
        isActive = true;
    }
    
    public abstract double calculateDiscount();
    public abstract String buyProduct(String artworkName, double artworkPrice);
    public abstract double calculateRewardPoint();
    public abstract void generateBill();
    public abstract String cancelProduct(String artworkName, String cancellationReason);
    

 public String display() {
    StringBuilder sb = new StringBuilder();
    sb.append("Visitor ID: ").append(visitorId).append("\n");
    sb.append("Name: ").append(fullName).append("\n");
    sb.append("Gender: ").append(gender).append("\n");
    sb.append("Contact: ").append(contactNumber).append("\n");
    sb.append("Registration Date: ").append(registrationDate).append("\n");
    sb.append("Ticket Type: ").append(ticketType).append("\n");
    sb.append("Ticket Cost: ").append(ticketCost).append("\n");
    sb.append("Visits: ").append(visitCount).append("\n");
    sb.append("Reward Points: ").append(rewardPoints).append("\n");
    sb.append("Cancel Limit: ").append(cancelLimit).append("\n");
    sb.append("Cancel Count: ").append(cancelCount).append("\n");
    sb.append("Cancel Reason: ").append(cancellationReason).append("\n");
    sb.append("Refund Amount: ").append(refundableAmount).append("\n");
    sb.append("Active: ").append(isActive).append("\n");
    sb.append("Bought: ").append(isBought).append("\n");
    sb.append("Buy Count: ").append(buyCount).append("\n");
    sb.append("Final Price: ").append(finalPrice).append("\n");
    sb.append("Discount: ").append(discountAmount).append("\n");
    sb.append("Artwork: ").append(artworkName).append("\n");
    sb.append("Artwork Price: ").append(artworkPrice).append("\n");
    
    return sb.toString();
}
}
