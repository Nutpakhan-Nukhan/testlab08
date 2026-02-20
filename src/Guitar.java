
public class Guitar extends StringInstrument {

	@Override
	public void pluck() {
		System.out.println("I pluck my guitar in classical music");
	}

	@Override
	public void play() { super.play();
		System.out.println("I play my guitar(Child)");

	}

}
