package day6;

import java.util.List;

public class JsonExporter extends BaseExporter{
    JsonExporter(String destinationFile){
        super(destinationFile);
    }

    @Override
    protected void writeFormattedData(List<String> mockRoute) {
        System.out.println("{\n \"routes\": [");
        for(int i=0 ; i< mockRoute.size() ; i++){
            String comma = (i < mockRoute.size()-1)?"," : "";
            System.out.println(" \""+mockRoute.get(i)+"\""+comma);
        }
        System.out.println("]\n}");
    }
}
