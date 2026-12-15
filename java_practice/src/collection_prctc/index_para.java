package collection_prctc;

public class index_para {
	
		static Object[] arr=new Object[10];
		static int index=0;
		public static void main(String[] args) {
			
				add(10);
				add(10.23);
				add('A');
				add("hello");
				add(true);
				printing();
			
		}
		static void add(Object a) {
			arr[index]=a;
			index++;
		}
		static void printing() {
			for(int i=0;i<arr.length;i++) {
				if(arr[i]!=null) {
					System.out.println(arr[i]);
				}
			}
		}

	}


