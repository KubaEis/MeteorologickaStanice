import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

static Scanner scanner = new Scanner(System.in);
void main() throws ZapornaTeplotaException, SpatnyZaznamException {
    File soubor = new File("pocasi.xml");
    if (!soubor.exists()) {
        System.out.println("Chyba: Soubor 'pocasi.xml' nebyl nalezen.");
        return;
    }

    try {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(soubor);
        doc.getDocumentElement().normalize();
        NodeList zaznamy = doc.getElementsByTagName("zaznam");


        System.out.println("ukol 1 ---------------------------------------------------");
        for (int i = 0; i < zaznamy.getLength(); i++) {
            Element zaznam = (Element) zaznamy.item(i);
            String mesto = zaznam.getElementsByTagName("mesto").item(0).getTextContent();
            String datum = zaznam.getElementsByTagName("datum").item(0).getTextContent();
            String pocasi = zaznam.getElementsByTagName("pocasi").item(0).getTextContent();
            String srazky = zaznam.getElementsByTagName("srazky_mm").item(0).getTextContent();
            String teplota = null;
            try {
                teplota = zaznam.getElementsByTagName("teplota").item(0).getTextContent();
                if (Double.parseDouble(teplota) < -10)
                    throw new ZapornaTeplotaException("VAROVANI: Extremni mraz - " + mesto + ", " + datum + ", " + teplota + ", " + pocasi + " C");
            } catch (ZapornaTeplotaException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(mesto + " | " + datum + " | teplota: " + teplota + " C | " + pocasi + " | srazky: " + srazky + "mm");
        }
        System.out.println("ukol 2 ---------------------------------------------------");
        for (int i = 0; i < zaznamy.getLength(); i++) {
            Element zaznam = (Element) zaznamy.item(i);
            String mesto = zaznam.getElementsByTagName("mesto").item(0).getTextContent();
            String datum = zaznam.getElementsByTagName("datum").item(0).getTextContent();
            String teplota = zaznam.getElementsByTagName("teplota").item(0).getTextContent();
            String pocasi = zaznam.getElementsByTagName("pocasi").item(0).getTextContent();
            String srazky = zaznam.getElementsByTagName("srazky_mm").item(0).getTextContent();
            String[] detumy = datum.split("-");
            if  (detumy[0].equals("2026")) {
                System.out.println(mesto + " | " + datum + " | teplota: " + teplota + " C | " + pocasi + " | srazky: " + srazky + "mm");
            }
        }
        System.out.println("mesto:");
        String m = scanner.nextLine().toLowerCase();
        for (int i = 0; i < zaznamy.getLength(); i++) {
            Element zaznam = (Element) zaznamy.item(i);
            String mesto = zaznam.getElementsByTagName("mesto").item(0).getTextContent();
            String datum = zaznam.getElementsByTagName("datum").item(0).getTextContent();
            String teplota = zaznam.getElementsByTagName("teplota").item(0).getTextContent();
            String pocasi = zaznam.getElementsByTagName("pocasi").item(0).getTextContent();
            String srazky = zaznam.getElementsByTagName("srazky_mm").item(0).getTextContent();
            if  (mesto.toLowerCase().equals(m)) {
                System.out.println(mesto + " | " + datum + " | teplota: " + teplota + " C | " + pocasi + " | srazky: " + srazky + "mm");
            }
        }

        System.out.println("ukol 3 ---------------------------------------------------");
        double prumernaTeplota = 0;
        double maximalniTeplota = 0;
        double minimalniTeplota = 0;
        for (int i = 0; i < zaznamy.getLength(); i++) {
            Element zaznam = (Element) zaznamy.item(i);
            String teplota = zaznam.getElementsByTagName("teplota").item(0).getTextContent();
            //prumerna teplolta
            prumernaTeplota += Double.parseDouble(teplota);
            //maximalni teplolta
            if (Double.parseDouble(teplota) > maximalniTeplota) {
                maximalniTeplota = Double.parseDouble(teplota);
            }
            //minimalni teplolta
            if (Double.parseDouble(teplota) < minimalniTeplota) {
                minimalniTeplota = Double.parseDouble(teplota);
            }
        }
        System.out.println("Prumerna teplota: " + prumernaTeplota/zaznamy.getLength());
        System.out.println("Maximalni teplota : " + maximalniTeplota);
        System.out.println("Minimalni teplota: " + minimalniTeplota);
        System.out.println("ukol 4 ---------------------------------------------------");
        int pocetJasno = 0 ;
        int pocetOblacno = 0 ;
        int pocetZatazeno = 0 ;
        int pocetDest = 0 ;
        int pocetSnih = 0 ;
        for (int i = 0; i < zaznamy.getLength(); i++) {
            Element zaznam = (Element) zaznamy.item(i);
            String pocasi = zaznam.getElementsByTagName("pocasi").item(0).getTextContent();
            if (pocasi.equals("jasno")) {
                pocetJasno++;
            }
            if (pocasi.equals("oblacno")) {
                pocetOblacno++;
            }
            if (pocasi.equals("zatazeno")) {
                pocetZatazeno++;
            }
            if (pocasi.equals("dest")) {
                pocetDest++;
            }
            if (pocasi.equals("snih")) {
                pocetSnih++;
            }
        }
        System.out.println("jasno: " + pocetJasno + "x | oblacno: " + pocetOblacno + "x | zatazeno: " + pocetZatazeno + "x | dest: " + pocetDest + "x | snih: " + pocetSnih + "x");
        System.out.println("ukol 6 ---------------------------------------------------");
        System.out.println("Datum: ");
        String datum = scanner.nextLine();
        System.out.println("Mesto: ");
        String mesto = scanner.nextLine();
        System.out.println("Teplota: ");
        double teplota = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Pocasi: ");
        String pocasi = scanner.nextLine();
        System.out.println("Srazky (mm): ");
        int srazky_mm = scanner.nextInt();
        scanner.nextLine();
        Zaznam z = new Zaznam(datum,mesto,teplota,pocasi,srazky_mm);
        try{
            if(z.kontrolaVztupu()){
                Element zaznamyZ = doc.getElementById("zaznamy");

                Element zaznam = doc.createElement("zaznam");

                Element datumZ = doc.createElement("datum");
                datumZ.appendChild(doc.createTextNode(datum));
                Element mestoZ = doc.createElement("mesto");
                mestoZ.appendChild(doc.createTextNode(mesto));
                Element teplotaZ = doc.createElement("teplota");
                teplotaZ.appendChild(doc.createTextNode(String.valueOf(teplota)));
                Element pocasiZ = doc.createElement("pocasi");
                pocasiZ.appendChild(doc.createTextNode(pocasi));
                Element srazky_mmZ = doc.createElement("srazky_mm");
                srazky_mmZ.appendChild(doc.createTextNode(String.valueOf(srazky_mm)));

                zaznam.appendChild(datumZ);
                zaznam.appendChild(mestoZ);
                zaznam.appendChild(teplotaZ);
                zaznam.appendChild(pocasiZ);
                zaznam.appendChild(srazky_mmZ);

                zaznamyZ.appendChild(zaznam);

                Transformer transformer = TransformerFactory.newInstance().newTransformer();
                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
                transformer.transform(new DOMSource(doc), new StreamResult());
            }else{
                throw new SpatnyZaznamException("Spatny zaznam");
            }
        }catch(SpatnyZaznamException e){} catch (TransformerConfigurationException e) {
            throw new RuntimeException(e);
        } catch (TransformerException e) {
            throw new RuntimeException(e);
        }

    } catch (SAXException | ParserConfigurationException | IOException e) {
        System.out.println("Chyba: " + e.getMessage());
    }
}
