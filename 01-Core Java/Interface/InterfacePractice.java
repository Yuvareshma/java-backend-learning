package Interface;

public class InterfacePractice {
    interface HouseTour {
        String home = "Home tour";
         default void printWelcome() {
            System.out.println("welcome to " + home);
        }
        abstract void calculateSqft(int length,int breadth);
    }
    interface PaintColor{
        abstract void paintColor();
    }
    static class kitchen implements HouseTour,PaintColor{
        int l,b;
        @Override
        public void calculateSqft(int l, int b){
            this.l=l;this.b=b;
            System.out.println("Sqft of the kitchen is "+(l*b));
        }
        @Override
        public void paintColor() {
            System.out.println("Paint color of the kitchen is Blue");
        }
    }
    static class hall implements HouseTour,PaintColor{
        int l,b;
        @Override
        public void calculateSqft(int l,int b){
            this.l=l;this.b=b;
            System.out.println("Sqft of the hall is "+(l*b));
        }
        @Override
        public void paintColor(){
            System.out.println("Paint color of the hall is Yellow");
        }
    }
    static class bedroom implements HouseTour,PaintColor{
        int l,b;
        @Override
        public void calculateSqft(int l,int b){
            this.l=l;this.b=b;
            System.out.println("Sqft of the bedroom is "+(l*b));
        }
        @Override
        public void paintColor(){
            System.out.println("Paint color of the bedroom is Beige");
        }
    }
    public static void main(String[] args){
        HouseTour kt=new kitchen();
        kt.printWelcome();
        kt.calculateSqft(20,20);
        ((kitchen)kt).paintColor();
        HouseTour hl=new hall();
        hl.calculateSqft(40,50);
        ((hall)hl).paintColor();
        HouseTour bd=new bedroom();
        bd.calculateSqft(50,50);
        ((bedroom)bd).paintColor();
    }
}
