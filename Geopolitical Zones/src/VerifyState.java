public class VerifyState {

    public String check(String state) {
        String zoneFound = "";

        for(GeopoliticalZones zones : GeopoliticalZones.values()){
            GeopoliticalZones eachZone = zones;

            for(String eachState : eachZone.getZone()){
                if(eachState.equalsIgnoreCase(state)){
                    zoneFound = eachZone.toString();
                }
            }

        }

        if(zoneFound.isEmpty()) throw new IllegalArgumentException("State Not Found");

        return zoneFound;
    }
}