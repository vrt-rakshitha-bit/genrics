package genirics;
class demo10<T,U>{
	private T value;
	private U name;
	public void setValue(T value,U name) {
		 this.value=value;
		 this.name=name;
	}
	public T getvalue() {
		return value;
	}
	public U getname() {
		return name;
	}
}
	public class boxw {
		public static void main(String args[]) {
			demo10<Integer,String> b1=new demo10<>();
			b1.setValue(100,"rakshi");
			System.out.println(b1.getvalue());
			demo10<String,Integer> b2=new demo10<>();
			b2.setValue("rakshi",100);
			System.out.println(b2.getvalue());
			
		}
	}
