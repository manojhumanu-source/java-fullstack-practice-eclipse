package collection_prtc_assignment;

import java.util.Vector;

public class rectangle {
	
		static void area(Vector v2,Vector v3) {
			for(int i=0;i<v2.size();i++) {
				int w=(int)v2.get(i);
				int h=(int)v2.get(i);
				int res=w*h;
				System.out.println(res);
			}
		}
		public static void main(String[] args) {
			Vector v1=new Vector();
			v1.add(10);
			v1.add(20);
			v1.add(30);
			v1.add(40);
			Vector v3=new Vector();
			v3.add(10);
			v3.add(20);
			v3.add(30);
			v3.add(40);
			area(v1,v3);
		}

	}



