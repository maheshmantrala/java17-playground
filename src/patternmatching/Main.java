package patternmatching;

public class Main {

	public static void main(String[] args) {
        Payment p=new upipayement();
        //old method
        if(p instanceof upipayement ) {
        	upipayement upi=(upipayement) p;
        	upi.processUpi();
        }
        //new method
        if(p instanceof upipayement upi) {
        	upi.processUpi();
        }
	}

}
