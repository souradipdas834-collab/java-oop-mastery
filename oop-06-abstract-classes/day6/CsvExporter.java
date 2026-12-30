package day6;

import java.util.List;
    public class CsvExporter extends BaseExporter{
        CsvExporter(String destinationFile){
            super(destinationFile);
        }

        @Override
        protected void writeFormattedData(List<String> mockRoute) {
            System.out.println("ID,ROUTE_PATH");
            for(int i=0 ; i< mockRoute.size() ; i++){
                System.out.println((i+1)+","+mockRoute.get(i));
            }
        }
    }

