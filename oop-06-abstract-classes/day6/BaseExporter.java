package day6;
// Abstract class: common blueprint for related classes but don't want to create object for that blueprint
// Abstract classes cannot be instantiated, no object
// Abstract method has no-body;
import java.util.List;

public abstract class BaseExporter {
    protected final String destinationFile;
    public BaseExporter(String destinationFile){
        this.destinationFile = destinationFile;
    }
    //1. TEMPLATE METHOD (final so children cannot break the workflow order)
    public final void export(List<String> mockRoute){
        if(!validate(mockRoute)){
            System.out.println("[ERROR] Export aborted: No routes to export");
            return;
        }
        System.out.println("Preparing files: "+destinationFile);
        writeFormattedData(mockRoute);// Calls child specific logic!
        System.out.println("Export complete!\n");
    }
    //2. CONCRETE SHARED METHOD (Every exported validates in the exact same way)
    private boolean validate(List<String> data){
        return data != null && !data.isEmpty();
    }
    //3. ABSTRACT METHOD (Children must implement how the data is formatted)
    protected abstract void writeFormattedData(List<String> mockRoute);
}
