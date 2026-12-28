package net.lemon.tpap.registry;

import net.lemon.tpap.TPAP;
import net.lemon.tpap.block.SculptorsStationBlock;
import net.lemon.tpap.block.StatueBlock;
import net.lemon.tpap.item.MoldSize;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TPAP.MODID);

    /** All registered statues. Drives the shared BE type's valid blocks and the creative tab. */
    public static final List<RegistryObject<StatueBlock>> STATUES = new ArrayList<>();
    public static final List<RegistryObject<Item>> STATUE_ITEMS = new ArrayList<>();
    public static final Map<String, List<StatueEntry>> GENUS_MAP = new LinkedHashMap<>();

    public record StatueEntry(String statueId, String genus, MoldSize moldSize,
                              RegistryObject<StatueBlock> block, RegistryObject<Item> item) {
    }

    //Add Statues below: registerStatue(statueId, genus, poseCount, proppable, moldSize)
    public static final RegistryObject<StatueBlock> TRICERATOPS_HORRIDUS = registerStatue("triceratops_horridus", "triceratops", 5, false, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> TARBOSAURUS_BATAAR = registerStatue("tarbosaurus_bataar", "tarbosaurus", 10, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> MARASUCHUS_LILLOENSIS = registerStatue("marasuchus_lilloensis", "marasuchus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> BARINASUCHUS_ARVELOI = registerStatue("barinasuchus_arveloi", "barinasuchus", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> PACHYRHINOSAURUS_CANADENSIS = registerStatue("pachyrhinosaurus_canadensis", "pachyrhinosaurus", 19, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> DESMODUS_DRACULAE = registerStatue("desmodus_draculae", "desmodus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ASILISAURUS_KONGWE = registerStatue("asilisaurus_kongwe", "asilisaurus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> KARPINSKIPRION_IVANOVI = registerStatue("karpinskiprion_ivanovi", "karpinskiprion", 5, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> PARADICEROS_MUKIRII = registerStatue("paradiceros_mukirii", "paradiceros", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> LIVYATAN_MELVILLEI = registerStatue("livyatan_melvillei", "livyatan", 6, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> MEGALONYX_JEFFERSONII = registerStatue("megalonyx_jeffersonii", "megalonyx", 7, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> SECODONTOSAURUS_OBTUSIDENS = registerStatue("secodontosaurus_obtusidens", "secodontosaurus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> APTERODON_MACROGNATHUS = registerStatue("apterodon_macrognathus", "apterodon", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ISISAURUS_COLBERTI = registerStatue("isisaurus_colberti", "isisaurus", 5, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> ENDOCERAS_GIGANTEUM = registerStatue("endoceras_giganteum", "endoceras", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> PAKICETUS_INACHUS = registerStatue("pakicetus_inachus", "pakicetus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> RAPHUS_CUCULLATUS = registerStatue("raphus_cucullatus", "raphus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> IRRITATOR_CHALLENGERI = registerStatue("irritator_challengeri", "irritator", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> PROTEOTHRINAX_LUDVIGSENI = registerStatue("proteothrinax_ludvigseni", "proteothrinax", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> CAUCASOCHASMA_ZHERIKHINI = registerStatue("caucasochasma_zherikhini", "caucasochasma", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> STUPENDEMYS_GEOGRAPHICUS_MALE = registerStatue("stupendemys_geographicus_male", "stupendemys", 7, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> STUPENDEMYS_GEOGRAPHICUS_FEMALE = registerStatue("stupendemys_geographicus_female", "stupendemys", 7, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> PTYCHODUS_LATISSIMUS = registerStatue("ptychodus_latissimus", "ptychodus", 5, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> IVOITES_SCHINDEWOLFI = registerStatue("ivoites_schindewolfi", "ivoites", 3, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ORTHACANTHUS_TEXENSIS = registerStatue("orthacanthus_texensis", "orthacanthus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SMILODON_FATALIS = registerStatue("smilodon_fatalis", "smilodon", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> LISOWICIA_BOJANI = registerStatue("lisowicia_bojani", "lisowicia", 8, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> TROPITES_SUBBULLATUS = registerStatue("tropites_subbullatus", "tropites", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SACHICASAURUS_VITAE = registerStatue("sachicasaurus_vitae", "sachicasaurus", 8, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> CERATOSAURUS_DENTISULCATUS = registerStatue("ceratosaurus_dentisulcatus", "ceratosaurus", 9, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> MONONYKUS_OLECRANUS = registerStatue("mononykus_olecranus", "mononykus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PULMONOSCORPIUS_KIRKTONENSIS = registerStatue("pulmonoscorpius_kirktonensis", "pulmonoscorpius", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DIMETRODON_GRANDIS = registerStatue("dimetrodon_grandis", "dimetrodon", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DUNKLEOSTEUS_TERRELLI = registerStatue("dunkleosteus_terrelli", "dunkleosteus", 6, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> HOMOSTEUS_FORMOSISSIMUS = registerStatue("homosteus_formosissimus", "homosteus", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> CHERNINIA_DENWAI = registerStatue("cherninia_denwai", "cherninia", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> AMBULOCETUS_NATANS = registerStatue("ambulocetus_natans", "ambulocetus", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> DACTYLIOCERAS_COMMUNE = registerStatue("dactylioceras_commune", "dactylioceras", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ALLODESMUS_DEMEREI = registerStatue("allodesmus_demerei", "allodesmus", 7, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> GIRAFFA_JUMAE = registerStatue("giraffa_jumae", "giraffa", 5, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> CERVALCES_SCOTTI = registerStatue("cervalces_scotti", "cervalces", 6, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> INOSTRANCEVIA_ALEXANDRI = registerStatue("inostrancevia_alexandri", "inostrancevia", 8, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> MEGANEURA_MONYI = registerStatue("meganeura_monyi", "meganeura", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ALIERASAURUS_RONCHII = registerStatue("alierasaurus_ronchii", "alierasaurus", 6, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> PHOLIDERPETON_ATTHEYI = registerStatue("pholiderpeton_attheyi", "pholiderpeton", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TULLIMONSTRUM_GREGARIUM = registerStatue("tullimonstrum_gregarium", "tullimonstrum", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HIPPOPOTAMUS_GORGOPS = registerStatue("hippopotamus_gorgops", "hippopotamus", 7, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> PROTELES_SEPTENTRIONALIS = registerStatue("proteles_septentrionalis", "proteles", 13, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> EOREDLICHIA_INTERMEDIA = registerStatue("eoredlichia_intermedia", "eoredlichia", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MEGALODON_SP = registerStatue("megalodon_sp", "megalodon", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CANADASPIS_PERFECTA = registerStatue("canadaspis_perfecta", "canadaspis", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> INDOHYUS_INDIRAE = registerStatue("indohyus_indirae", "indohyus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> BISON_LATIFRONS = registerStatue("bison_latifrons", "bison", 7, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> TAPIRUS_CALIFORNICUS = registerStatue("tapirus_californicus", "tapirus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> RAJASAURUS_NARMADENSIS = registerStatue("rajasaurus_narmadensis", "rajasaurus", 8, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> KARIRIDRACO_DIANAE = registerStatue("kariridraco_dianae", "kariridraco", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> QUETZALCOATLUS_NORTHROPI = registerStatue("quetzalcoatlus_northropi", "quetzalcoatlus", 14, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> POSTOSUCHUS_KIRKPATRICKI = registerStatue("postosuchus_kirkpatricki", "postosuchus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ETJOSUCHUS_RECURVIDENS = registerStatue("etjosuchus_recurvidens", "etjosuchus", 5, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> APATOSAURUS_LOUISAE = registerStatue("apatosaurus_louisae", "apatosaurus", 19, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> STEGOSAURUS_STENOPS = registerStatue("stegosaurus_stenops", "stegosaurus", 18, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> CONCAVENATOR_CORCOVATUS = registerStatue("concavenator_corcovatus", "concavenator", 24, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> JONKERIA_TRUCULENTA = registerStatue("jonkeria_truculenta", "jonkeria", 9, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> BALAENOPTERA_MUSCULUS = registerStatue("balaenoptera_musculus", "balaenoptera", 26, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> VIVAXOSAURUS_TRAUTSCHOLDI = registerStatue("vivaxosaurus_trautscholdi", "vivaxosaurus", 10, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CORVUS_CORAX = registerStatue("corvus_corax", "corvus", 14, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ARCTODUS_SIMUS = registerStatue("arctodus_simus", "arctodus", 9, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> BEELZEBUFO_AMPINGA = registerStatue("beelzebufo_ampinga", "beelzebufo", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> KEUPPIA_LEVANTE = registerStatue("keuppia_levante", "keuppia", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DICKINSONIA_COSTA = registerStatue("dickinsonia_costa", "dickinsonia", 3, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ANOMALOCARIS_CANADENSIS = registerStatue("anomalocaris_canadensis", "anomalocaris", 10, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> AQUILOLAMNA_MILARCAE = registerStatue("aquilolamna_milarcae", "aquilolamna", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> OMNIDENS_AMPLUS = registerStatue("omnidens_amplus", "omnidens", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> EUROPASAURUS_HOLGERI = registerStatue("europasaurus_holgeri", "europasaurus", 16, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> ODOCOILEUS_VIRGINIANUS_MALE = registerStatue("odocoileus_virginianus_male", "odocoileus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ODOCOILEUS_VIRGINIANUS_FEMALE = registerStatue("odocoileus_virginianus_female", "odocoileus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DIPLOCAULUS_MAGNICORNIS = registerStatue("diplocaulus_magnicornis", "diplocaulus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> EQUUS_OCCIDENTALIS = registerStatue("equus_occidentalis", "equus", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MAIP_MACROTHORAX = registerStatue("maip_macrothorax", "maip", 21, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> SHRINGASAURUS_INDICUS_FEMALE = registerStatue("shringasaurus_indicus_female", "shringasaurus", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SHRINGASAURUS_INDICUS_MALE = registerStatue("shringasaurus_indicus_male", "shringasaurus", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TATARSTANICHTHYS_BANNIKOVI = registerStatue("tatarstanichthys_bannikovi", "tatarstanichthys", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MACLURINA_CUNEATA = registerStatue("maclurina_cuneata", "maclurina", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CLADOCYCLUS_GARDNERI = registerStatue("cladocyclus_gardneri", "cladocyclus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PLECTRONOCERAS_CAMBRIA = registerStatue("plectronoceras_cambria", "plectronoceras", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ONCORHYNCHUS_RASTROSUS = registerStatue("oncorhynchus_rastrosus", "oncorhynchus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> THRINAXODON_LIORHINUS = registerStatue("thrinaxodon_liorhinus", "thrinaxodon", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> QUAESTIO_SIMPSONORUM = registerStatue("quaestio_simpsonorum", "quaestio", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SYNTHETOCERAS_TRICORNATUS_MALE = registerStatue("synthetoceras_tricornatus_male", "synthetoceras", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SYNTHETOCERAS_TRICORNATUS_FEMALE = registerStatue("synthetoceras_tricornatus_female", "synthetoceras", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TERATORNIS_MARRIAMI = registerStatue("teratornis_merriami", "teratornis", 14, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> OTAVIA_ANTIQUA = registerStatue("otavia_antiqua", "otavia", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> LYTOSPIRA_GERULUS = registerStatue("lytospira_gerulus", "lytospira", 10, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MOBULAVERMIS_ADUSTUS = registerStatue("mobulavermis_adustus", "mobulavermis", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> AMPYX_PRISCUS = registerStatue("ampyx_priscus", "ampyx", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DICTYONEMA_RETIFRORME = registerStatue("dictyonema_retiforme", "dictyonema", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HALLUCIGENIA_SPARSA = registerStatue("hallucigenia_sparsa", "hallucigenia", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MESOSAURUS_TENUIDENS = registerStatue("mesosaurus_tenuidens", "mesosaurus", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> KIMBERELLA_QUADRATA = registerStatue("kimberella_quadrata", "kimberella", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PLATYGONUS_COMPRESSUS = registerStatue("platygonus_compressus", "platygonus", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_PURPLE = registerStatue("mimetaster_hexagonalis_purple", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_BLUE = registerStatue("mimetaster_hexagonalis_blue", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_YELLOW = registerStatue("mimetaster_hexagonalis_yellow", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_WHITE = registerStatue("mimetaster_hexagonalis_white", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_TAN = registerStatue("mimetaster_hexagonalis_tan", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MIMETASTER_HEXAGONALIS_PINK = registerStatue("mimetaster_hexagonalis_pink", "mimetaster", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TUDITANUS_PUNCTULATUS = registerStatue("tuditanus_punctulatus", "tuditanus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> WIWAXIA_CORRUGATA = registerStatue("wiwaxia_corrugata", "wiwaxia", 10, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PATERINA_ZENOBIA = registerStatue("paterina_zenobia", "paterina", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PALAEOPGRAGMODICTYA_SPINOSA = registerStatue("palaeophragmodictya_spinosa", "palaeophragmodictya", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MICROMITRA_SCULPTILIS = registerStatue("micromitra_sculptilis", "micromitra", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HELICOLOCELLUS_CANTORI = registerStatue("helicolocellus_cantori", "helicolocellus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MAMMUT_PACIFICUS = registerStatue("mammut_pacificus", "mammut", 23, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> EOCYATHISPONGIA_QIANIA = registerStatue("eocyathispongia_qiania", "eocyathispongia", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ARAXOCERAS_LATISSIMUM = registerStatue("araxoceras_latissimum", "araxoceras", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> LEVISOCERAS_EDWARDSI = registerStatue("levisoceras_edwardsi", "levisoceras", 14, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> VILLEBRUNASTER_FEZOUATAENSIS = registerStatue("villebrunaster_fezouataensis", "villebrunaster", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> URUS_MARITIMUS = registerStatue("ursus_maritimus", "urus", 43, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> ORARISTRIX_BREA = registerStatue("oraristrix_brea", "oraristrix", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PARANTHROPUS_BOISEI_OH5 = registerStatue("paranthropus_boisei_oh5", "paranthropus", 11, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> ANTARCTOSUCHUS_POLYODON = registerStatue("antarctosuchus_polyodon", "antarctosuchus", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HISPANOPITHECUS_LAIETANUS = registerStatue("hispanopithecus_laietanus", "hispanopithecus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> RHAMPHINION_JENKINSI = registerStatue("rhamphinion_jenkinsi", "rhamphinion", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> LYSTROSAURUS_MACCAIGI = registerStatue("lystrosaurus_maccaigi", "lystrosaurus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CAPTORHINUS_AGUTI = registerStatue("captorhinus_aguti", "captorhinus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PALAEONISCUM_FEIESLEBEN = registerStatue("palaeoniscum_freiesleben", "palaeoniscum", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PINGUINUS_IMPENNIS = registerStatue("pinguinus_impennis", "pinguinus", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> THYLACINUS_CYNOCEPHALUS = registerStatue("thylacinus_cynocephalus", "thylacinus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> COMAHUESUCHUS_BONAPARTEI = registerStatue("comahuesuchus_bonapartei", "comahuesuchus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> VELOCIRAPTOR_MONGOLIENSIS = registerStatue("velociraptor_mongoliensis", "velociraptor", 19, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MONGOLARACHNE_JURASSICA_MALE = registerStatue("mongolarachne_jurassica_male", "mongolarachne", 22, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MONGOLARACHNE_JURASSICA_FEMALE = registerStatue("mongolarachne_jurassica_female", "mongolarachne", 22, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MESSAPICETUS_GREGARIUS = registerStatue("messapicetus_gregarius", "messapicetus", 21, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HAIKOUICHTHYS_ERCAICUNENSIS = registerStatue("haikouichthys_ercaicunensis", "haikouichthys", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HERCOSESTRIA_CRIBROSA = registerStatue("hercosestria_cribrosa", "hercosestria", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SKIKAMAIA_AKASAKAENSIS = registerStatue("shikamaia_akasakaensis", "shikamaia", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TARCHIA_TUMANOVAE = registerStatue("tarchia_tumanovae", "tarchia", 25, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> SAUROLOPHUS_ANGUSTRIOSTRIS = registerStatue("saurolophus_angustirostris", "saurolophus", 24, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> MEGARACHNE_SERVINEI = registerStatue("megarachne_servinei", "megarachne", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SELENOPELTIS_BUCHI = registerStatue("selenopeltis_buchi", "selenopeltis", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SACABAMBASPIS_JANVIERI = registerStatue("sacabambaspis_janvieri", "sacabambaspis", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MACROCYSTIS_PYRIFERA = registerStatue("macrocystis_pyrifera", "macrocystis", 14, true, MoldSize.PLANE);
    public static final RegistryObject<StatueBlock> FOULONIA_PEREGRINA = registerStatue("foulonia_peregrina", "foulonia", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PLATYPELTOIDIES_CUERVOAE = registerStatue("platypeltoides_cuervoae", "platypeltoides", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> OLENELLUS_THOMPSONI = registerStatue("olenellus_thompsoni", "olenellus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> FRITZASPIS_GENERALIS = registerStatue("fritzaspis_generalis", "fritzaspis", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CHOIA_CARTERI = registerStatue("choia_carteri", "choia", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CHAUVELICYSTIS_SPINOSA = registerStatue("chauvelicystis_spinosa", "chauvelicystis", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ARCHAEOCONULARIA_INSIGNIS = registerStatue("archaeoconularia_insignis", "archaeoconularia", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SYMPHYSURUS_EBBESTADI = registerStatue("symphysurus_ebbestadi", "symphysurus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> FALLOTASPIS_LONGA = registerStatue("fallotaspis_longa", "fallotaspis", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MOSIENIA_MACNAUGHTONI = registerStatue("mosienia_macnaughtoni", "mosienia", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> AEGIROCASSIS_BENMOULAI = registerStatue("aegirocassis_benmoulai", "aegirocassis", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PARALITHODES_CAMTCHATICUS = registerStatue("paralithodes_camtschaticus", "paralithodes", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> IOCRINUS_SUBCRASSUS = registerStatue("iocrinus_subcrassus", "iocrinus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DEINOCHEIRUS_MIRIFICUS = registerStatue("deinocheirus_mirificus", "deinocheirus", 8, true, MoldSize.HUGE);
    public static final RegistryObject<StatueBlock> HEUS_FOERSTERI = registerStatue("heus_foersteri", "heus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> COOPEROCERAS_TEXANUM = registerStatue("cooperoceras_texanum", "cooperoceras", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CHARNIA_MASONI = registerStatue("charnia_masoni", "charnia", 12, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> JAKAPOL_KANIUKURA = registerStatue("jakapil_kaniukura", "jakapil", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> STREPSODISCUS_AUSTRINUS = registerStatue("strepsodiscus_austrinus", "strepsodiscus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> CHIPPEWAELLA_PATELLITHECA = registerStatue("chippewaella_patellitheca", "chippewaella", 11, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PROFALLOTASPIS_JAKUTENSIS = registerStatue("profallotaspis_jakutensis", "profallotaspis", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SINOERMEOCERAS_MARYWADEAE = registerStatue("sinoeremoceras_marywadeae", "sinoeremoceras", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> NECTOCARIS_PTERYX = registerStatue("nectocaris_pteryx", "nectocaris", 13, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ANAS_PLATYRHYNCHOS_MALE = registerStatue("anas_platyrhynchos_male", "anas", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ANAS_PLATYRHYNCHOS_FEMALE = registerStatue("anas_platyrhynchos_female", "anas", 15, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ARCESTES_GIGANTOGALEATUS = registerStatue("arcestes_gigantogaleatus", "arcestes", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TORNOCERAS_SP = registerStatue("tornoceras_sp", "tornoceras", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> FURCA_MAURETANICA = registerStatue("furca_mauretanica", "furca", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TREPASSIA_WARDAE = registerStatue("trepassia_wardae", "trepassia", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> COLPOCORYPHE_GRANDIS = registerStatue("colpocoryphe_grandis", "colpocoryphe", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> DIKELOKEPHALINA_BRENCHLEYI = registerStatue("dikelokephalina_brenchleyi", "dikelokephalina", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PSEUDOONEOTODUS_BECKMANNI = registerStatue("pseudooneotodus_beckmanni", "pseudooneotodus", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PROCONODONTUS_MUELLERI = registerStatue("proconodontus_muelleri", "proconodontus", 5, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ELLESMEROCERAS_HUMAHUACAENSIS = registerStatue("ellesmeroceras_humahuacaensis", "ellesmeroceras", 12, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> SPHENODISCUS_LOBATUS = registerStatue("sphenodiscus_lobatus", "sphenodiscus", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MARIELLA_OEHLERTI = registerStatue("mariella_oehlerti", "mariella", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> OLUGINA_BONDARENKOAE = registerStatue("olugina_bondarenkoae", "olugina", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> VAVELIKSIA_VELIKANOVI = registerStatue("vaveliksia_velikanovi", "vaveliksia", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> FEDOMIA_MIKHAILI = registerStatue("fedomia_mikhaili", "fedomia", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> PARAWOCKLUMERIA_PARADOXA = registerStatue("parawocklumeria_paradoxa", "parawocklumeria", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ANFESTA_STANKOVSKII = registerStatue("anfesta_stankovskii", "anfesta", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HALLIDAYA_BRUERI = registerStatue("hallidaya_brueri", "hallidaya", 9, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ALBUMARES_BRUNSAE = registerStatue("albumares_brunsae", "albumares", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> ASKEPASMA_TODDENSE = registerStatue("askepasma_toddense", "askepasma", 6, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TRIBRACHIDIUM_HERALDICUM = registerStatue("tribrachidium_heraldicum", "tribrachidium", 7, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> TRIBRACHIDIUM_GEHLINGI = registerStatue("tribrachidium_gehlingi", "tribrachidium", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> WAPTIA_FIELDENSIS = registerStatue("waptia_fieldensis", "waptia", 8, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> INOCERAMUS_STENSTRUPI = registerStatue("inoceramus_stenstrupi", "inoceramus", 7, true, MoldSize.MEDIUM);
    public static final RegistryObject<StatueBlock> CRYOLOPHOSAURUS_ELLIOTI = registerStatue("cryolophosaurus_ellioti", "cryolophosaurus", 8, true, MoldSize.LARGE);
    public static final RegistryObject<StatueBlock> PRAVITOCERAS_SIGMOIDALE = registerStatue("pravitoceras_sigmoidale", "pravitoceras", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> HAMULINA_ASTIERIANA = registerStatue("hamulina_astieriana", "hamulina", 4, true, MoldSize.SMALL);
    public static final RegistryObject<StatueBlock> MOUTONICERAS_NODOSUM = registerStatue("moutoniceras_nodosum", "moutoniceras", 4, true, MoldSize.SMALL);



    public static final RegistryObject<SculptorsStationBlock> SCULPTORS_STATION = BLOCKS.register("sculptors_station",
            () -> new SculptorsStationBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(2.5F).noOcclusion()));

    private static RegistryObject<StatueBlock> registerStatue(String statueId, String genus, int poseCount,
                                                              boolean proppable, MoldSize moldSize) {
        RegistryObject<StatueBlock> block = BLOCKS.register(statueId,
                () -> new StatueBlock(statueId, genus, poseCount, proppable, BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .sound(SoundType.STONE)
                        .strength(1.5F, 6.0F)
                        .noOcclusion()
                        .noCollission()
                ));

        RegistryObject<Item> item = ModItems.ITEMS.register(statueId, () -> new BlockItem(block.get(), new Item.Properties()));
        STATUES.add(block);
        STATUE_ITEMS.add(item);
        GENUS_MAP.computeIfAbsent(genus, g -> new ArrayList<>())
                .add(new StatueEntry(statueId, genus, moldSize, block, item));
        return block;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}