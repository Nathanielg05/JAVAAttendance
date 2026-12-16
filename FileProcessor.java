import java.io.File;	
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.Objects;


/**
 * @version	1.8.0_181
 */
public class FileProcessor {	
	private static   Scanner inputFile;
	private static   PrintWriter outputFile;
	private String   fileName;	
	private boolean  writeFlag;
	private boolean  readFlag;

	public FileProcessor(String fileNameIn){
		setFileName(fileNameIn);
	}

	/**
 	    getFileName() gets fileName
 	    @return The String fileName
 	 */
	public String getFileName(){
		return fileName;
	}
	
	/**
 	    getInputFile() gets inputFile 
 	    @return The Scanner inputFile
 	 */ 
	public Scanner getInputFile(){
		return inputFile;
	}
	
	/**
 	    getOutputFile() gets outputFile
 	    @return The PrintWriter outputFile
 	 */
	public PrintWriter getOutputFile(){
		return outputFile;
	}

	/**
 	    getWriteFlag() gets writeFlag
 	    @return The boolean writeFlag
 	 */
	public boolean getWriteFlag(){
		return writeFlag;
	}
	
	/**
 	    getReadFlag() gets readFlag
 	    @return The boolean readFlag
 	 */
	public boolean getReadFlag(){
		return readFlag;
	}

	/**
		setFileName() sets fileName
		@param inFileName The String parameter
	*/
	private void setFileName(String inFileName){
		fileName = inFileName;
	}
	
	/**
 	   setInputFile() sets inputFile
	 */
	private void setInputFile(){
		try{
			inputFile = new Scanner(new File( getFileName() ));
		}	
		catch(FileNotFoundException e){ 
			String output =
		    "----------------------------------------------------\n" +
			"FATAL ERROR: File Not Found Exception               \n" +
			"'" + getFileName() + "' is not in this directory    \n" +
			"----------------------------------------------------\n" ;
			System.err.println(output);
			//close file	
			closeFile();
			e.printStackTrace();
			System.exit(1);
		}
		finally{}
	}

	/**
 	   setOutputFile() sets outputFile
 	 */
	private void setOutputFile(){
		try{
			outputFile = new PrintWriter(getFileName());
		}
		catch(IOException e){
			String output = 
		    "----------------------------------------------------\n" +
			"FATAL ERROR: File Not Found Exception               \n" +
			"Issue writing to: '" + getFileName() +            "'\n" +	
			"----------------------------------------------------\n" ;
			System.err.println(output);
			//close file	
			closeFile();
			e.printStackTrace();
			System.exit(1);
		}
		finally{}
	}  

	/**
 	    setWriteFlag() sets writeflag
 	    @param inFlag The boolean parameter
 	 */
	private void setWriteFlag(boolean inFlag){
		writeFlag = inFlag;
	}	

	/**
 	    setReadFlag() sets the readFlag
 	    @param inFlag The boolean parameter
 	 */
	private void setReadFlag(boolean inFlag){
		readFlag = inFlag;
	}	

	/**
 	    openFileR() does the following: 
 	    (1) calls setReadFlag(true)
 	    (2) calls setInputFile()
 	 */ 
	public void openFileR(){	
		setReadFlag(true);
		setWriteFlag(false);
		setInputFile();
	}

	/**
	    openFileW() does the following:
 	    (1) calls setWriteFlag(true)
	    (2) calls setOutputFile()
	 */
	public void openFileW(){	
		setWriteFlag(true);
		setReadFlag(false);
		setOutputFile();
	}

	/**
 	    hasNextLine() calls hasNext()
 	    @return True if hasNext, otherwise False
 	 */ 
	public boolean hasNextLine(){	
		return getInputFile().hasNext();
	}
	
	/**
 	    fileExists() checks if a file exists in the directory
 	    @return True if the file exists, otherwise False
 	 */
	public boolean fileExists(){
		return new File( getFileName() ).exists();
	} 

	/**
 	    fileExists(string) checks if a file exists in the directory
 	    @param fileName The String parameter
 	    @return True if the file exists, otherwise False
 	 */
	public static boolean fileExists(String fileName){
		return new File(fileName).exists();
	} 

	/**
 	    readLine() reads a line from a file
 	    @return The String line
 	 */
	public String readLine(){	
		try{
			if(getReadFlag() && !getWriteFlag()){
				if(hasNextLine()){
					String line = getInputFile().nextLine();
					return line;
				} 
				else
					return null;
			}
			else
				throw new WriteReadMismatchException();
		}
		catch(WriteReadMismatchException e){
			String output =
		    "----------------------------------------------------\n" +
			"FATAL ERROR: Write Read Mismatch Exception          \n" +
			"readFlag must be true and writeFlag must be false   \n" +
			"Try openFile[W|R]"                                    + "\n" +
			"----------------------------------------------------\n" ;
			System.err.println(output);
			//close file
			closeFile();
			e.printStackTrace();
			System.exit(1);
			return null;
		}
		finally{}
	}

	/**
 	    writeLine(string) writes a lineIn of text to a file
 	    @param lineIn The String parameter
 	 */
	public void writeLine(String lineIn){
		try{
			if(getWriteFlag() && !getReadFlag())
				getOutputFile().print(lineIn);
			else
				throw new WriteReadMismatchException();
		}
		catch(WriteReadMismatchException e){
			String output =
		    "----------------------------------------------------" + "\n" +
			"FATAL ERROR: Write Read Mismatch Exception          " + "\n" +
			"writeFlag must be true and readFlag must be false   " + "\n" +
			"Try openFile[W|R]"                                    + "\n" +
			"----------------------------------------------------" + "\n" ;
			System.err.println(output);
			closeFile();
			e.printStackTrace();
			System.exit(1);
		}
		finally{}
	}

	/** 
 	    closeFile() closes files with open flags
 	 */ 
	public void closeFile(){
        closeFileR();
        closeFileW();
	}
	
	 /**
	    closeFileR() closes files with an open readFlag()
	 */
	public void closeFileR(){	
		if(getReadFlag())
			getInputFile().close();
	}
	 
	 /**
	    closeFileW() closes files with an open writeFlag()
	 */
	public void closeFileW(){
		if(getWriteFlag())
	    	getOutputFile().close();
	}

	/**
 	    isEmpty(String) checks if file is empty
 	    @param fileNameIn The String parameter
 	    @return True if empty, otherwise false
 	 */
	public static boolean isEmpty(String fileNameIn){
		File file = new File(fileNameIn);
		return (file.length() == 0);
	}
	
	/**
	    createNewNew(string) creates a new file fileNameIn
	    @param fileNameIn The String parameter
	 */
	public static void createNewFile(String fileNameIn){
		//boolean flag = false;		
		try{
			File newFile = new File(fileNameIn);
			//create new file
			newFile.createNewFile();
		}
		catch(IOException e){
			String output = 
		    "----------------------------------------------------\n" +
			"FATAL ERROR: IO Exception                           \n" +
			"Cannot create file with name consisting of epsilon  \n" +
			"----------------------------------------------------\n" ;
			System.err.println(output);	
			e.printStackTrace();
			System.exit(1);
		}
		finally{}
	}

	/**
		deleteFile() deletes fileName from the directory
	*/
	public void deleteFile(){
		closeFile();
		File deleteFile = new File(getFileName());
		deleteFile.delete();	
	}

	/** 
		deleteFile(String) deletes file from the directory
		@param inFileName The String paramter
	*/
	public static void deleteFile(String inFileName){
		File deleteFile = new File(inFileName);
		deleteFile.delete();
	}

	/** 
		emptyFile() deletes a file and creates a new one
	*/
	public void emptyFile(){
		deleteFile();
		createNewFile(getFileName());
	}

	/**
		emptyFile(String) deletes a file and creates a new one
		@param inFileName The String paramter
	*/
	public static void emptyFile(String inFileName){
		deleteFile(inFileName);
		createNewFile(inFileName);
	}

	/**
 	    toString() returns the data member(s)
 	    @return 	The String data member(s)
 	 */ 
	public String toString(){
		return 		
		"----------------------------------------------------\n" +
		"file name:  " + getFileName()                    + "\n" +
		"write flag: " + getWriteFlag()                   + "\n" +
		"read flag:  " + getReadFlag()                    + "\n" +
		"----------------------------------------------------\n" ;
	}

	/**
 	    hashCode hash based on all the data member(s)
 	    @return	The hash of all the data member(s)
 	 */
	@Override
	public int hashCode(){
		return Objects.hash(
			getInputFile(),
			getOutputFile(),
			getFileName(),
			getWriteFlag(),
			getReadFlag());
	}

	/**
 	    equals(Object) overrides equals based on data member(s)
 	    @return	True if equal, otherwise False
 	 */
	@Override
	public boolean equals(Object that){
		if(this == that)
			return true;
		if(!(that instanceof FileProcessor))
			return false;
		FileProcessor fileProc = (FileProcessor)that;
		return
			fileProc.getInputFile()		== getInputFile()  &&
			fileProc.getOutputFile()	== getOutputFile() &&
			fileProc.getFileName()		== getFileName()   &&
			fileProc.getWriteFlag()		== getWriteFlag()  &&
			fileProc.getReadFlag()		== getReadFlag();
	}   
}