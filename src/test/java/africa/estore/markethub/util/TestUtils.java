package africa.estore.markethub.util;

import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class TestUtils {
    private TestUtils() {}

    public static List<MultipartFile> getTestMediaFiles() {
        try {
            Path imagesFile = Path.of("src/main/resources/assets/images.jpeg");
            Path imagesOneFile = Path.of("src/main/resources/assets/imagesOne.jpeg");
            Path imagesTwoFile = Path.of("src/main/resources/assets/imagesTwo.jpeg");
            Path snaptikFile = Path.of("src/main/resources/assets/snaptik.mp4");
            return List.of(
                    new MockMultipartFile("images", Files.newInputStream(imagesFile)),
                    new MockMultipartFile("imagesOne", Files.newInputStream(imagesOneFile)),
                    new MockMultipartFile("imagesTwo", Files.newInputStream(imagesTwoFile)),
                    new MockMultipartFile("snaptik", Files.newInputStream(snaptikFile))
            );
        }catch (IOException ex){
            ex.printStackTrace();
            throw new RuntimeException(ex);
        }
    }
}
