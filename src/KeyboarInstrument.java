
public abstract class KeyboarInstrument extends MusicIntrument{
	private int numberofkey;
	KeyboarInstrument(int numberofkey){
		super();
		this.numberofkey = numberofkey;
	}
	
	
	public abstract void press();
}
