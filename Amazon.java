public class Amazon implements CloudHostingProvider, CDNProvider, CloudStorageProvider {

    @Override
    public void createServer(String region) {
        System.out.println("Amazon: Creating a server in region " + region);
    }

    @Override
    public void listServers(String region) {
        System.out.println("Amazon: Listing all servers in region " + region);
    }

    @Override
    public String getCDNAddress() {
        return "cdn.amazon.com";
    }

    @Override
    public void storeFile(String name) {
        System.out.println("Amazon S3: Storing file " + name);
    }

    @Override
    public String getFile(String name) {
        return "Amazon S3: Retrieved file " + name;
    }
}
