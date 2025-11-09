package FG;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ejer {
	private static File archivo;
	private static boolean pagina = false;

	public void rellenar() throws IOException {
		try {
			FileOutputStream fos = new FileOutputStream(archivo);
			int contador = 99;
			while (contador != -1) {
				fos.write(contador);
				contador--;

			}
			fos.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void mostrar(boolean mostrar) {
		Scanner sc = new Scanner(System.in);
		boolean volverCero = true;
		int contador = 0;
		int contador2 = 0;
		try {
			System.out.println(archivo.getName());
			System.out.println(archivo.length());
			if (mostrar) {
				System.out.println("Esta en la pagina 2");
			} else {
				System.out.println("Esta en la pagina 1");
			}
			FileInputStream fis = new FileInputStream(archivo);
			System.out.println("f c: 0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f");
			if (!mostrar) {
				while (contador < 16) {
					if (contador < 10) {
						System.out.print(contador + ":  ");
					} else {
						switch (contador) {
						case 10:
							System.out.print("a:  ");
							break;
						case 11:
							System.out.print("b:  ");
							break;
						case 12:
							System.out.print("c:  ");
							break;
						case 13:
							System.out.print("d:  ");
							break;
						case 14:
							System.out.print("e:  ");
							break;
						case 15:
							System.out.print("f:  ");
							break;
						}
					}
					int c = fis.read();
					while (contador2 < 16) {
						if (c == -1) {
							System.out.print("-  ");
						} else {
							if (c < 10) {
								switch (contador) {
								case 9:
									System.out.print("0" + c + " ");
									break;
								case 8:
									System.out.print("0" + c + " ");
									break;
								case 7:
									System.out.print("0" + c + " ");
									break;
								case 6:
									System.out.print("0" + c + " ");
									break;
								case 5:
									System.out.print("0" + c + " ");
									break;
								case 4:
									System.out.print("0" + c + " ");
									break;
								case 3:
									System.out.print("0" + c + " ");
									break;
								case 2:
									System.out.print("0" + c + " ");
									break;
								case 1:
									System.out.print("0" + c + " ");
									break;
								case 0:
									if (volverCero) {
										System.out.print("0" + c + " ");
										volverCero = false;
									}
									System.out.print("- ");
									break;
								}
							} else {
								System.out.print(c + " ");
							}
						}
						c = fis.read();
						contador2++;
					}
					contador2 = 0;
					System.out.println();
					contador++;
				}

			} else {
				while (contador < 16) {
					if (contador < 10) {
						System.out.print(contador + ":  ");
					} else {
						switch (contador) {
						case 10:
							System.out.print("a:  ");
							break;
						case 11:
							System.out.print("b:  ");
							break;
						case 12:
							System.out.print("c:  ");
							break;
						case 13:
							System.out.print("d:  ");
							break;
						case 14:
							System.out.print("e:  ");
							break;
						case 15:
							System.out.print("f:  ");
							break;
						}
					}
					int c = fis.read();
					while (contador2 < 16) {
						if (c < 32) {
							System.out.print("?. ");
						} else {
							char a = (char) c;
							System.out.print(a + ". ");

						}
						c = fis.read();
						contador2++;
					}
					contador2 = 0;
					System.out.println();
					contador++;
				}

			}
			fis.close();
			System.out.println("Siguiente pagina, pon 1");
			String seleccionar = sc.nextLine();
			if (seleccionar.equals("1")) {
				if (pagina == false) {
					pagina = true;
				} else {
					pagina = false;
				}
				mostrar(pagina);
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void cambiar() {
		Scanner sc = new Scanner(System.in);
		try {

			System.out.println("Fila del que quieres cambiar: ");
			int fila = sc.nextInt();
			System.out.println("Byte del que quieres cambiar: ");
			int bytee = sc.nextInt();
			System.out.println("Que euieres poner");
			byte cambio = sc.nextByte();
			if ((fila > 16 || fila < -1) || (bytee > 16 || bytee < -1)) {
				System.out.println("Esos numero no esta en el rango");
			} else {
				RandomAccessFile raf = new RandomAccessFile(archivo, "rw");
				int avance = (fila + 1) * 16 + 4 - (16 - bytee);
				raf.seek(avance);
				int ant = raf.read();
				raf.write(cambio);
				raf.close();
				System.out.println(archivo.getName() + ", modificado byte " + avance + ", habia 0x" + (ant - 1)
						+ ", se modifica a 0x" + cambio);
				mostrar(false);

			}
		} catch (InputMismatchException e) {
			System.err.println("Introduzca un valor numerico");
			sc.nextLine();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void buscar() {
		Scanner sc = new Scanner(System.in);
		boolean encontrado = false;
		try {
			System.out.println("Que quieres buscar");
			String buscar = sc.nextLine();
			char xxx = buscar.charAt(0);
			FileInputStream fis = new FileInputStream(archivo);
			int c = fis.read();
			while (c != -1) {
				char a = (char) c;
				if (xxx == a) {
					encontrado = true;
				}
				c = fis.read();
			}
			if (encontrado) {
				System.out.println("Si se encontro");
				mostrar(true);
			} else {
				System.out.println("No se encontro");
			}

			fis.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		ejer main = new ejer();
		Scanner sc = new Scanner(System.in);
		System.out.println("Ponga la ruta del fichero que quiere usar: ");
		String ruta = sc.nextLine();

		boolean acabar = false;

		archivo = new File(ruta);
		try {
			if (archivo.createNewFile()) {
				System.out.println("Archivo creado");
				main.rellenar();
			} else {
				System.out.println("Archivo ya existente");
				System.out.println(
						"Si quiere escribirlo por primera ver o reescribirlo pulse 1, sino ponga cualquier otro caracter");
				String eleccion = sc.nextLine();
				if (eleccion.equals("1")) {
					main.rellenar();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		while (!acabar) {
			try {
				System.out.println("Bienvenido al menu");
				System.out.println("1. Mostrar páginas");
				System.out.println("2. Cambiar byte");
				System.out.println("3. Buscar");
				System.out.println("4. Salir");
				System.out.println();
				System.out.print("Seleccione una opcion: ");
				int elegir = sc.nextInt();

				switch (elegir) {
				case 1:
					main.mostrar(pagina);
					break;
				case 2:
					main.cambiar();
					break;
				case 3:
					main.buscar();
					break;
				case 4:
					acabar = true;
					break;
				default:
					System.out.println("Elige un numero correcto");
				}
			} catch (InputMismatchException e) {
				System.err.println("Introduzca un valor numerico");
				sc.nextLine();
			}
		}

		System.out.println("Hasta la próxima");

	}

}
