package h1;

public class Bruch {
int zaehler, nenner;

	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}

	private int ggT(int x, int y) {
		x = Math.abs(x);
		y = Math.abs(y);
		while(y != 0) {
			int temp = y;
			y = x % y;
			x = temp;
		}
		return x;
	}
	
	public void shorten() {
		int teiler = ggT(this.zaehler, this.nenner);
		this.zaehler = this.zaehler / teiler;
		this.nenner = this.nenner / teiler;
	}
	
	public boolean hasSameValueAs(Bruch b) {
		Bruch thisCopy = new Bruch(this.zaehler, this.nenner);
		Bruch bCopy = new Bruch(b.zaehler, b.nenner);
		thisCopy.shorten();
		bCopy.shorten();
		return thisCopy.zaehler == bCopy.zaehler && thisCopy.nenner == bCopy.nenner;
	}
}
