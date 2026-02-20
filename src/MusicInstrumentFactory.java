
public class MusicInstrumentFactory {
	public MusicIntrument getInstrument(String instrument){
	  	if(instrument ==null)
			return null;
		if(instrument.equalsIgnoreCase("guitar"))
			return new Guitar();
		if(instrument.equalsIgnoreCase("violin"))
			return new Violin();
		if(instrument.equalsIgnoreCase("piano"))
			return new Piano(100);
		if(instrument.equalsIgnoreCase("keyboard"))
			return new Keyboards(50);

	    return null;
	} 

	}

