
public class main {

	public static void main(String[] args) {
		System.out.println("--MusicIntrument test--");
		MusicIntrument m = new Guitar();
		m.play();
		//m.pluck(); //not ok
		System.out.println("--StringInstrument test--");
		StringInstrument g = new Guitar();
		g.play();
		g.pluck();
		
		//guitar
		MusicInstrumentFactory factory1 = new MusicInstrumentFactory();
		MusicIntrument m1 = factory1.getInstrument("guitar");
		m1.play();//ok
		//m1.pluck(); //not ok
		StringInstrument g1 = (StringInstrument) m1;
		g1.play();
		g1.pluck();
		
		//violin
		MusicInstrumentFactory factory2 = new MusicInstrumentFactory();
		MusicIntrument n1 = factory2.getInstrument("violin");
		n1.play();//ok
		//m1.pluck(); //not ok
		StringInstrument v1 = (StringInstrument) n1;
		g1.play();
		g1.pluck();
		
		//keyboard
		MusicInstrumentFactory factory3 = new MusicInstrumentFactory();
		MusicIntrument o1 = factory3.getInstrument("keyboard");
		o1.play();//ok
		//m1.press(); //not ok
		KeyboarInstrument k1 = (KeyboarInstrument) o1;
		k1.play();
		k1.press();
		
		//Piano
		MusicInstrumentFactory factory4 = new MusicInstrumentFactory();
		MusicIntrument q1 = factory4.getInstrument("piano");
		q1.play();//ok
		//m1.press(); //not ok
		KeyboarInstrument p1 = (KeyboarInstrument) q1;
		p1.play();
		p1.press();
	
		
		MusicIntrument  m2 = new Guitar();
		m2.play();
	}

}
