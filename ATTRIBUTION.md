# Media & Data Attribution

All photographs bundled in Craftora (`app/src/main/res/drawable-nodpi/*.webp`) are genuine, properly licensed Wikimedia Commons photographs converted locally to lean WebP format for offline use. No AI-generated craft photographs or fabricated artisan portraits are used.

## Bundled Craft & Lesson Photographs (WebP)

| Local Asset | Subject | Author | License | Source |
|---|---|---|---|---|
| `craft_thanjavur_doll.webp` | Thanjavur Thalaiyatti Bommai doll | Yercaud-elango | CC BY 4.0 | https://commons.wikimedia.org/wiki/File:Thanjavur_thalaiyaati_bommai-1-thanjavur-india.jpg |
| `craft_kanchipuram_silk.webp` | Kanchipuram pit-loom silk warp | McKay Savage | CC BY 2.0 | https://commons.wikimedia.org/wiki/File:Silk_Sari_Weaving_at_Kanchipuram,_Tamil_Nadu.jpg |
| `craft_madhubani_painting.webp` | Madhubani folk painting | Bhuvana Meenakshi | CC BY-SA 3.0 | https://commons.wikimedia.org/wiki/File:Madhubani_painting_by_Bhuvana_Meenakshi.jpg |
| `craft_jaipur_blue_pottery.webp` | Jaipur Blue Pottery display (Albert Hall Museum) | Neek-Theri | CC BY-SA 4.0 | https://commons.wikimedia.org/wiki/File:Jaipur_Blue_Pottery_Display%2C_Albert_Hall_Museum.jpg |
| `craft_odisha_pattachitra.webp` | Classical Odisha Pattachitra | Sumita Roy Dutta | CC BY-SA 4.0 | https://commons.wikimedia.org/wiki/File:Odisha_Pattachitra_DSCN1052_04.jpg |
| `craft_thanjavur_painting.webp` | Thanjavur gold-foil panel painting | Klien rai | CC BY-SA 4.0 | https://commons.wikimedia.org/wiki/File:Thanjavur_art_from_south_India.jpg |
| `craft_madurai_malli.webp` | Madurai Malli jasmine buds | எஸ்ஸார் | CC BY-SA 3.0 | https://commons.wikimedia.org/wiki/File:A_bunch_of_Madurai_Malligai_-_Jasmine_flower_of_Madurai.JPG |
| `craft_bhavani_jamakkalam.webp` | Bhavani Jamakkalam woven blanket | Booradleyp1 | CC BY-SA 4.0 | https://commons.wikimedia.org/wiki/File:Jamakalam.jpg |
| `craft_banarasi_brocade.webp` | Varanasi Banarasi silk & gold brocade | Unknown author | Public domain | https://commons.wikimedia.org/wiki/File:%27Sari%27_from_Varanasi_(north-central_India),_silk_and_gold-wrapped_silk_yarn_with_supplementary_weft_brocade.jpg |
| `craft_kalamkari.webp` | Kalamkari narrative textile | The British Museum | CC BY-SA 4.0 | https://commons.wikimedia.org/wiki/File:Kalamkari_painting_of_Lord_Vishnu_on_serpent_Ananta.jpg |

## Geographical Map Boundaries

- **Asset:** `app/src/main/assets/india_map_states.json` (`3,873` vertices, 28 official Indian states + 6 UTs)
- **Source:** Curated India state/UT GeoJSON (`udit-001/india-maps-data`)
- **Projection:** Latitude-corrected aspect scaling (`cos 22°`) with Douglas-Peucker simplification (`eps = 0.75`) and mathematically verified interior centroid pins.
