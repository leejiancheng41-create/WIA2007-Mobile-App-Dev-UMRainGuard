package com.um.rainguard.ui.hazardmap;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * The buildings a student can choose in the report form. Names and positions come from
 * OpenStreetMap (© OpenStreetMap contributors, ODbL), downloaded on 23 December 2026.
 */
final class CampusPlaces {
    private CampusPlaces() {
    }

    private static CampusMap.Site at(String name, String zone, String label, double lat, double lng) {
        float[] pin = CampusMap.percent(lat, lng);
        return new CampusMap.Site(name, zone, label, pin[0], pin[1], lat, lng);
    }

    static final List<CampusMap.Site> ALL = Collections.unmodifiableList(Arrays.asList(
            // Faculties and academic buildings
            at("Academy of Islamic Studies (API)", "Faculty buildings", "API", 3.13289, 101.65741),
            at("Academy of Malay Studies (APM)", "Faculty buildings", "APM", 3.12476, 101.65248),
            at("Asia-Europe Institute", "Faculty buildings", "Asia-Europe Institute", 3.12536, 101.65927),
            at("Department of Chemistry", "Faculty buildings", "Chemistry", 3.12203, 101.65459),
            at("Department of Geology", "Faculty buildings", "Geology", 3.1223, 101.65237),
            at("Department of Physics", "Faculty buildings", "Physics", 3.123, 101.65314),
            at("Engineering Tower", "Faculty buildings", "Engineering Tower", 3.11787, 101.65563),
            at("Faculty of Arts and Social Sciences", "Faculty buildings", "Arts and Social Sciences", 3.12109, 101.65185),
            at("Faculty of Built Environment", "Faculty buildings", "Built Environment", 3.11633, 101.6552),
            at("Faculty of Business and Economics", "Faculty buildings", "Business and Economics", 3.1186, 101.65275),
            at("Faculty of Computer Science and IT (FSKTM)", "Faculty buildings", "FSKTM", 3.12841, 101.65049),
            at("Faculty of Creative Arts", "Faculty buildings", "Creative Arts", 3.12106, 101.65695),
            at("Faculty of Dentistry", "Faculty buildings", "Dentistry", 3.11123, 101.65319),
            at("Faculty of Education", "Faculty buildings", "Education", 3.12014, 101.65239),
            at("Faculty of Engineering", "Faculty buildings", "Faculty of Engineering", 3.11747, 101.6551),
            at("Faculty of Languages and Linguistics", "Faculty buildings", "Languages and Linguistics", 3.12243, 101.65092),
            at("Faculty of Law", "Faculty buildings", "Law", 3.11799, 101.66122),
            at("Faculty of Medicine", "Faculty buildings", "Medicine", 3.11519, 101.65286),
            at("Faculty of Pharmacy", "Faculty buildings", "Pharmacy", 3.11529, 101.65187),
            at("Faculty of Science", "Faculty buildings", "Faculty of Science", 3.12411, 101.65381),
            at("Faculty of Science Dean's Office", "Faculty buildings", "Science Dean's Office", 3.12228, 101.65384),
            at("Faculty of Science Lecture Hall Complex (KDK)", "Faculty buildings", "KDK", 3.12524, 101.65415),
            at("Foundation Studies in Science (PASUM)", "Faculty buildings", "PASUM", 3.12284, 101.65887),
            at("Graduate School of Business", "Faculty buildings", "Graduate School of Business", 3.11938, 101.65326),
            at("Institute for Advanced Studies", "Faculty buildings", "Advanced Studies", 3.12457, 101.65947),
            at("Institute of Biological Sciences", "Faculty buildings", "Biological Sciences", 3.12296, 101.65458),
            at("Institute of Mathematical Sciences", "Faculty buildings", "Mathematical Sciences", 3.12402, 101.65432),
            at("Sport and Exercise Sciences", "Faculty buildings", "Sport and Exercise Sciences", 3.13004, 101.6597),
            // Residential colleges
            at("KK1 (Tuanku Abdul Rahman)", "KK1", "KK1", 3.11741, 101.65938),
            at("KK2 (Tuanku Bahiyah)", "KK2", "KK2", 3.11764, 101.65723),
            at("KK3 (Tuanku Kurshiah)", "KK3", "KK3", 3.12409, 101.65046),
            at("KK4 (Bestari)", "KK4", "KK4", 3.12504, 101.6494),
            at("KK5 (Dayasari)", "KK5", "KK5", 3.12752, 101.65851),
            at("KK6 (Ibnu Sina)", "KK6", "KK6", 3.115, 101.65503),
            at("KK7 (Za'ba)", "KK7", "KK7", 3.1262, 101.65062),
            at("KK8 (Kinabalu)", "KK8", "KK8", 3.1299, 101.64932),
            at("KK9 (Tun Syed Zahiruddin)", "KK9", "KK9", 3.12119, 101.64545),
            at("KK10 (Tun Ahmad Zaidi)", "KK10", "KK10", 3.1311, 101.65038),
            at("KK11 (Ungku Aziz)", "KK11", "KK11", 3.12952, 101.66087),
            at("KK12 (Raja Dr. Nazrin Shah)", "KK12", "KK12", 3.1254, 101.66069),
            at("KK13", "KK13", "KK13", 3.12035, 101.6403),
            at("International House", "Central campus", "International House", 3.1195, 101.63736),
            // Other places
            at("Ar-Rahman Mosque", "Central campus", "Ar-Rahman Mosque", 3.11792, 101.66277),
            at("Chancellery", "Central campus", "Chancellery", 3.1203, 101.65768),
            at("CITrA", "Central campus", "CITrA", 3.121, 101.65145),
            at("Dewan Tunku Canselor (DTC)", "Central campus", "DTC hall", 3.12146, 101.65656),
            at("Examination Hall", "Central campus", "Examination Hall", 3.11519, 101.6588),
            at("Experimental Theatre", "Central campus", "Experimental Theatre", 3.12147, 101.65607),
            at("High Impact Research Building (HIR)", "Central campus", "HIR", 3.12251, 101.65658),
            at("IT Centre (PTM)", "Central campus", "IT Centre", 3.12327, 101.65156),
            at("JPPHB Office", "Central campus", "JPPHB", 3.12754, 101.66043),
            at("KL Gate", "Central campus", "KL Gate", 3.11876, 101.66302),
            at("Main Library", "Central campus", "Main Library", 3.12036, 101.65406),
            at("Medical Library", "Central campus", "Medical Library", 3.11433, 101.65341),
            at("Museum of Asian Art", "Central campus", "Museum of Asian Art", 3.1182, 101.65318),
            at("Perdanasiswa Complex (KPS)", "Central campus", "KPS", 3.12042, 101.65573),
            at("PJ Gate", "Central campus", "PJ Gate", 3.11578, 101.65109),
            at("Research Management Centre", "Central campus", "Research Management Centre", 3.12394, 101.65989),
            at("Rimba Ilmu Botanical Garden", "Central campus", "Rimba Ilmu garden", 3.1311, 101.65778),
            at("Rumah Universiti", "Central campus", "Rumah Universiti", 3.12239, 101.65757),
            at("Security Office", "Central campus", "Security Office", 3.12066, 101.65701),
            at("Sports Centre", "Central campus", "Sports Centre", 3.13016, 101.65927),
            at("Student Health Clinic", "Central campus", "Student Health Clinic", 3.12182, 101.65259),
            at("Swimming Pool", "Central campus", "Swimming Pool", 3.12882, 101.65958),
            at("UM Arena", "Central campus", "UM Arena", 3.13097, 101.65888),
            at("UM Medical Centre (PPUM)", "Central campus", "PPUM", 3.1125, 101.65458),
            at("UM Specialist Centre", "Central campus", "UM Specialist Centre", 3.1166, 101.65075),
            at("Varsity Lake", "Central campus", "Varsity Lake", 3.11924, 101.65748),
            at("Za'ba Memorial Library", "Central campus", "Za'ba Library", 3.11865, 101.65357)));
}
