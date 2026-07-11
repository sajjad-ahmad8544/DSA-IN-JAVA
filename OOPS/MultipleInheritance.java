public class MultipleInheritance {
    public static void main(String[] args) {
        
        SmartPhone  sp = new SmartPhone();

        sp.takePhoto();
        sp.makeCall();
        sp.browse();
    }
}

interface Camera{
    void takePhoto();
    
}

interface Phone{
    void makeCall();
}

interface Internet{
    void browse();
}

class SmartPhone implements Camera, Phone, Internet{

    public void takePhoto(){
        System.out.println("Taking a photo...");
    }

    public void makeCall(){
        System.out.println("Calling...");
    }

    public void browse(){
        System.out.println("Browsing Internet...");
    }
}