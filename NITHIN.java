package generics;
import java.util.*;
public class NITHIN {
public static void main(String[] args) {
	Studentss st1=new Studentss();
	st1.setNames("anchal");
	st1.setRoll(255);
	st1.setDepart("ECE");

	Studentss st2=new Studentss();
	st2.setNames("pravallika");
	st2.setRoll(338);
//	st2.setDepart("ECE");

	Studentss st3=new Studentss();
	st3.setNames("sadhanaa");
	st3.setRoll(370);
//	st3.setDepart("ECE");
	
	ArrayList<Studentss> list=new ArrayList<>();
	list.add(st1);
	list.add(st2);
	list.add(st3);
	System.out.println(list);
	
}
}
class Studentss{
	String names;
	int roll;
	static String depart;
	public void setNames(String names) {
		this.names=names;
	}
	public String getNames() {
		return names;
	}
	public void setRoll(int roll) {
		this.roll=roll;
	}
	public int getRoll() {
		return roll;
	}
	public void setDepart(String depart) {
		this.depart=depart;
	}
	public String getDepart() {
	return depart;	
	}
	public String toString() {
	return names+" "+roll+" "+depart;
	
	}

}
