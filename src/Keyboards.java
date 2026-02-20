
public class Keyboards extends KeyboarInstrument {
	private int key;
	Keyboards(int key){
		super(key);
		this.key = key;
	}
	@Override
	public void press() {
		System.out.println("I press my keyboards in classical music");
		System.out.println(key);

	}

	@Override
	public void play() {
		System.out.println("I play my keyboards");

	}

}
