package com.um.rainguard.ui.hazardmap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import com.um.rainguard.data.model.CampusZones;
import com.um.rainguard.data.model.HazardPublic;

import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

public class CampusPlacesTest {
    @Test
    public void everyPlaceIsUniqueOnCampusAndInAKnownZone() {
        Set<String> names = new HashSet<>();
        for (CampusMap.Site site : CampusMap.places()) {
            assertTrue(site.name, names.add(site.name.toLowerCase()));
            assertTrue(site.name, CampusZones.ALL.contains(site.zone));
            assertTrue(site.name, CampusMap.distanceMeters(site.lat, site.lng,
                    CampusMap.UM_CENTER_LAT, CampusMap.UM_CENTER_LNG) < 2000.0);
            assertTrue(site.name, CampusMap.valid(site.x, site.y));
        }
    }

    @Test
    public void everyCollegeHasItsOwnZone() {
        for (int number = 1; number <= 13; number++) {
            String zone = "KK" + number;
            CampusMap.Site college = null;
            for (CampusMap.Site site : CampusPlaces.ALL) if (site.zone.equals(zone)) college = site;
            assertNotNull(zone, college);
            assertEquals(zone, CampusMap.zoneFor(college.lat, college.lng));
        }
    }

    @Test
    public void aMapTapNearABuildingUsesItsName() {
        assertEquals("Near FSKTM", CampusMap.fallbackLabel(3.12841, 101.65049));
        assertEquals("Faculty buildings", CampusMap.zoneFor(3.12841, 101.65049));
    }

    @Test
    public void aNamedPlaceWithoutCoordinatesStillGetsItsPin() {
        HazardPublic hazard = new HazardPublic();
        hazard.locationName = "Faculty of Law";
        assertEquals(3.11799, CampusMap.latLng(hazard)[0], 0.00001);
        assertEquals("Faculty buildings", CampusMap.position(hazard).zone);
    }

    @Test
    public void everyPlaceCanBeShownOnTheStreetMap() {
        for (CampusMap.Site site : CampusMap.places()) {
            MapCamera camera = new MapCamera(352);
            camera.resize(950, 990);
            camera.pan(camera.screenX(site.lng) - 475, camera.screenY(site.lat) - 495);
            float x = camera.screenX(site.lng), y = camera.screenY(site.lat);
            assertTrue(site.name + " " + x + "," + y, x >= 0 && x <= 950 && y >= 0 && y <= 990);
        }
    }
}
