
public abstract class StringInstrument extends MusicIntrument{
	
	public abstract void pluck();
	
	@Override
	public void play() {
		System.out.println(" StringInstrument: Playing (Parent)");
	}
	
}
