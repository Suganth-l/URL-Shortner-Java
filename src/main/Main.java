package main;

import java.util.Scanner;

import dao.UrlDAO;
import model.Url;
import service.UrlService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UrlService service = new UrlService();
        UrlDAO dao = new UrlDAO();

        System.out.print("Enter URL: ");

        String originalUrl = sc.nextLine();

        String shortCode =
                service.generateShortCode();

        Url url =
                new Url(
                        originalUrl,
                        shortCode
                );

        dao.saveUrl(url);

        System.out.println(
                "Short URL: https://shortly.in/"
                        + shortCode
        );

        sc.close();
    }
}