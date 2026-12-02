class Secret {

    private int secretId;
    private String secretName;
    private String owner;
    private String expiryDate;

    public Secret(int secretId, String secretName, String owner, String expiryDate) {
        this.secretId = secretId;
        this.secretName = secretName;
        this.owner = owner;
        this.expiryDate = expiryDate;
    }

    public void displaySecret() {
        System.out.println("\nSecret ID   : " + secretId);
        System.out.println("Secret Name : " + secretName);
        System.out.println("Owner       : " + owner);
        System.out.println("Expiry Date : " + expiryDate);
    }
}
