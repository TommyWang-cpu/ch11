public class RGBLab{
	public static void main(String[] args){
		
		RGBColor c1 = new RGBColor(200, 100, 300);
		RGBColor c2 = c1;
		RGBColor c3 = new RGBColor(200, 100, 255);
		System.out.println(c1);
		System.out.println(c1 == c3);
		System.out.println(c1.equals(c3));
		c2.brighten(50);
		System.out.println(c1);
		RGBColor c4 = c1.mix(c3);
		System.out.println(c4);
		c4.inverse();
		System.out.println(c4.toHex());
		System.out.println(c1 == c2);
		
		/*B3b
		 * (1) 
		 * Because c1 and c2 shares the same value, change either
		 * will change both since both share one single (same) value.
		 * 
		 * (2)
		 * 
		 * 
		 * 
		 * (3)
		 * Because when using inverse, it creates a new variable 
		 * which is seperated from c4 itself. So when print out
		 * hex code(second-last line) of c4 is still the original c4.
		/* B3b
		*/
		
		
	}
	
	public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		int ab = a.brightness();
		int bb = b.brightness();
		int cb = c.brightness();
	}
}
