package laundry.view;

import java.awt.Component;
import java.util.concurrent.*;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class Tugas {
    private Tugas() { }

    /** Menjalankan akses database di background. */
    public static <T> void jalankan(Component induk, Callable<T> kerja,
            Consumer<T> selesai) {
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return kerja.call();
            }

            @Override
            protected void done() {
                try {
                    selesai.accept(get());
                } catch (ExecutionException e) {
                    Throwable s = e.getCause();
                    String pesan = s instanceof IllegalStateException
                            || s instanceof IllegalArgumentException
                            ? s.getMessage() : "Gagal mengakses database.";
                    JOptionPane.showMessageDialog(induk, pesan);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }.execute();
    }

    public static DefaultTableModel tabel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }
}