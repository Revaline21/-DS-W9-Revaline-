package item.ml;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TreeMLBBTutorial {
    
    static class ItemNode {
        String name;
        String note;
        List<ItemNode> children;
        
        ItemNode(String name, String note) {
            this.name = name;
            this.note = note;
            this.children = new ArrayList<>();
        }
        
        void addChild(ItemNode child) {
            children.add(child);
        }
}

static void printTree(ItemNode node, int level) {
    if (node == null) return;
    String indent = " ".repeat(level);
    System.out.println(indent + "- " + node.name + " -> " + node.note);
    
    for (ItemNode child : node.children) {
        printTree(child, level + 1);
    }
}
static void printAllBuildPaths(ItemNode node, List<String> path) {
    if (node == null) return;
    
    path.add(node.name);
    if (node.children.isEmpty()) {
        System.out.println(String.join(" -> ", path));
    } 
    else {
        for (ItemNode child : node.children) {
            printAllBuildPaths(child, path);
        }
    }
    path.remove(path.size() - 1);
}

static int countNodes(ItemNode node) {
    if (node == null) return 0;
    
    int total = 1;
    for (ItemNode child : node.children) {
        total += countNodes(child);
    }
    return total;
}

static int countLeaves(ItemNode node) {
    if (node == null) return 0;
    if (node.children.isEmpty()) return 1;
    
    int total = 0;
    for (ItemNode child : node.children) {
        total += countLeaves(child);
    }
    return total;
}

static int height(ItemNode node) {
    if (node == null) return 0;
    if (node.children.isEmpty()) return 1;
    
    int maxChildHeight = 0;
    for (ItemNode child : node.children) {
        maxChildHeight = Math.max(maxChildHeight, height(child));
    }
    return 1 + maxChildHeight;
}

static boolean findPath(ItemNode node, String target, List<String> path) {
    if (node == null) return false;
    
    path.add(node.name);
    
    if (node.name.equalsIgnoreCase(target)) {
        return true;
    }
    
    for (ItemNode child : node.children) {
        if (findPath(child, target, path)) {
            return true;
        }
    }
    
    path.remove(path.size() - 1);
    return false;
}

static ItemNode findNode(ItemNode node, String target) {
    if (node == null) return null;

    if (node.name.equalsIgnoreCase(target)) {
        return node;
    }

    for (ItemNode child : node.children) {
        ItemNode found = findNode(child, target);
        if (found != null) {
            return found;
        }
    }

    return null;
}
static ItemNode buildGlobalMagicTree() {
    ItemNode magicWand = new ItemNode("Magic Wand", "Basic Magic Item");
    ItemNode bookOfSages = new ItemNode("Book of Sages", "Basic Magic Item");
    ItemNode powerCrystal = new ItemNode("Power Crystal", "Basic Mana Item");
    ItemNode vitalityCrystal = new ItemNode("Vitality Crystal", "Basic HP Item");

    ItemNode mysteryCodex = new ItemNode("Mystery Codex", "Tier 2 Item");
    magicWand.addChild(mysteryCodex); 

    ItemNode exoticVeil = new ItemNode("Exotic Veil", "Tier 2 Item");
    exoticVeil.addChild(mysteryCodex);

    ItemNode holyCrystal = new ItemNode("Holy Crystal", "High Magic Power");
    holyCrystal.addChild(magicWand);
    holyCrystal.addChild(magicWand);
    holyCrystal.addChild(magicWand);

    ItemNode lightningTruncheon = new ItemNode("Lightning Truncheon", "Burst Damage");
    lightningTruncheon.addChild(magicWand);
    lightningTruncheon.addChild(bookOfSages);
    lightningTruncheon.addChild(powerCrystal);

    ItemNode wishingLantern = new ItemNode("Wishing Lantern", "Anti High HP");
    wishingLantern.addChild(magicWand);
    wishingLantern.addChild(bookOfSages);
    wishingLantern.addChild(powerCrystal);

    ItemNode glowingWand = new ItemNode("Glowing Wand", "Burn Effect");
    glowingWand.addChild(exoticVeil);
    glowingWand.addChild(vitalityCrystal);
    
    ItemNode geniusWand = new ItemNode("Genius Wand", "Magic Defense Reduction");
    geniusWand.addChild(exoticVeil);
    geniusWand.addChild(magicWand);

    ItemNode divineGlaive = new ItemNode("Divine Glaive", "Magic Penetration");
    divineGlaive.addChild(magicWand);
    divineGlaive.addChild(mysteryCodex);

    ItemNode bloodWings = new ItemNode("Blood Wings", "Late Game Power");
    bloodWings.addChild(magicWand);
    bloodWings.addChild(magicWand);

    ItemNode magicShop = new ItemNode("Magic Shop", "Database");

    magicShop.addChild(holyCrystal);
    magicShop.addChild(lightningTruncheon);
    magicShop.addChild(wishingLantern);
    magicShop.addChild(glowingWand);
    magicShop.addChild(geniusWand);
    magicShop.addChild(divineGlaive);
    magicShop.addChild(bloodWings);

    return magicShop;
}
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    ItemNode rootDatabase = buildGlobalMagicTree();

    System.out.println("=== MAGIC EQUIPMENT CRAFTING SYSTEM ===");

    System.out.print("Masukkan nama item: ");
    String input = scanner.nextLine().trim();

    if (input.isEmpty()) {
        System.out.println("Input tidak boleh kosong!");
        return;
    }

    ItemNode item = findNode(rootDatabase, input);

    if (item == null) {
        System.out.println("\n[ERROR] Item tidak ditemukan.");
        scanner.close();
        return;
    }

    System.out.println("\n=== DETAIL ITEM ===");
    System.out.println("Nama : " + item.name);
    System.out.println("Note : " + item.note);

    System.out.println("\n=== TREE STRUCTURE ===");
    printTree(item, 0);

    System.out.println("\n=== BUILD PATH ===");
    printAllBuildPaths(item, new ArrayList<>());

    System.out.println("\n=== STATISTIK ===");
    System.out.println("Total Node   : " + countNodes(item));
    System.out.println("Total Leaf   : " + countLeaves(item));
    System.out.println("Tinggi Tree  : " + height(item));

    scanner.close();
}
}