package InterviewQuestions.Exception;

/*If the superclass method does not declare an exception, subclass overridden method cannot declare the checked exception but
it can declare unchecked exception.

If the superclass method declares an exception, subclass overridden method can declare same, subclass exception or no 
exception but cannot declare parent exception.*/


//  Quick Rule to Remember

//  Parent Method	                         Child Method	                       Valid?
//  throws IOException	                throws IOException	                        ✅
//  throws IOException	                throws FileNotFoundException	            ✅
//  throws IOException	                no exception	                            ✅
//  throws IOException	                throws Exception	                        ❌
//  no exception	                    throws IOException	                        ❌
//  no exception	                    throws RuntimeException                     ✅

class Parent {
	
	/** Purpose: Performs the sap operation. */
	void sap() throws CustomException{
		System.out.println("test 1");
	}

//	void test2() {
//		System.out.println("test 2");
//	}
//	
//	
//	void test3() throws IOException{
//		System.out.println("test 3");
//	}
	
}

/** Purpose: Encapsulates exception overide example behavior; it solves the represented coding problem. Owner: Virendra Gupta. */
public class ExceptionOverideExample extends Parent {
	void sap() {
//		try {
//			System.out.println("test 2");
//		}catch (CustomException e) { // Exception CustomException is never thrown in body of corresponding try statement
//			// TODO: handle exception
//		}
	}
//	void test2() throws IOException {
//		System.out.println("test 1");
//	}
	
	/** Purpose: Performs the test3 operation. */
	void test3() {
		System.out.println("test 3");
	}

		public static void main(String[] args) {
		ExceptionOverideExample obj = new  ExceptionOverideExample();
//		obj.sap();
		
		Parent obj2 = new  ExceptionOverideExample();
//		obj2.sap();
	}

}
