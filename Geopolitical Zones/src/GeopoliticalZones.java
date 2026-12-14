public enum GeopoliticalZones {
        SOUTHSOUTH("AkwaIbom", "Bayelsa", "Cross-River", "Delta", "Edo", "Rivers"),
        NORTHEAST("Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"),
        NORTHCENTRAL("Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau"),
        SOUTHEAST("Abia", "Anambra", "Ebonyi", "Enugu", "Imo"),
        SOUTHWEST("Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"),
        NORTHWEST("Kaduna", "Kastina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara");

        private final String [] states;

        GeopoliticalZones(String... states) {
            this.states = states;
        }

        public String [] getZone(){
            return states;
        }

    }

