class MobileDirectory {
     HashMap<String , String >map =new HashMap<>();
    MobileDirectory() {
        // code here
       map=new HashMap<>();
    }

    void put(String mobileNumber, String name) {
        
        // code here
        map.put(mobileNumber,name);
    }

        
    String get(String mobileNumber) {
        // code here
       return map.getOrDefault(mobileNumber,"-1");
    }
        

    void remove(String mobileNumber) {
        // code here
        map.remove(mobileNumber);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna