class CPU {
	class Processor {
		int core;
		String manufacturer;
		Processor(int core,String manufacturer){
			this.core=core;
			this.manufacturer=manufacturer;
			}
		
	void displayProcessor(){
		System.out.println("Core :"+ core);
		System.out.println("Manufacturer :" +manufacturer);
		}
	}
static class RAM{
	int memory;
	String manufacturer;
	RAM(int memory,String manufacturer){
		this.memory=memory;
		this.manufacturer=manufacturer;
	}
	void displayRam(){
		System.out.println("Memory :"+ memory);
		System.out.println("Manufacturer :"+ manufacturer);
		}
	}
}
public class cpu{
	public static void main(String[] args){
	CPU cpu=new CPU();
	CPU.Processor processor = cpu.new Processor(8,"intel");
	processor.displayProcessor();
	System.out.println();
	CPU.RAM ram= new CPU.RAM(16,"DDR4");
	ram.displayRam();
}
}
	
	
