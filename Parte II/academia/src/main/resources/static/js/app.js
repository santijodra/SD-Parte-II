document.addEventListener("DOMContentLoaded", function () {

   
    const estilosModal = document.createElement("style");

    estilosModal.textContent = `
        .modal-fondo {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.60);
            display: none;
            justify-content: center;
            align-items: center;
            z-index: 9999;
        }

        .modal-fondo.activo {
            display: flex;
        }

        .modal-caja {
            width: 90%;
            max-width: 430px;
            background: white;
            border-radius: 18px;
            padding: 28px;
            box-shadow: 0 14px 40px rgba(0, 0, 0, 0.35);
            text-align: center;
            animation: aparecerModal 0.22s ease;
        }

        .modal-icono {
            font-size: 42px;
            margin-bottom: 10px;
        }

        .modal-caja h2 {
            margin: 0 0 12px 0;
            color: #064e3b;
            font-size: 24px;
        }

        .modal-caja p {
            margin: 0 0 24px 0;
            color: #52616b;
            line-height: 1.5;
        }

        .modal-botones {
            display: flex;
            justify-content: center;
            gap: 12px;
            flex-wrap: wrap;
        }

        .modal-btn {
            border: none;
            border-radius: 9px;
            padding: 11px 18px;
            font-weight: bold;
            cursor: pointer;
            font-size: 14px;
        }

        .modal-btn-cancelar {
            background: #e5e7eb;
            color: #1f2933;
        }

        .modal-btn-cancelar:hover {
            background: #d1d5db;
        }

        .modal-btn-eliminar {
            background: #dc2626;
            color: white;
        }

        .modal-btn-eliminar:hover {
            background: #b91c1c;
        }

        @keyframes aparecerModal {
            from {
                opacity: 0;
                transform: translateY(18px) scale(0.97);
            }

            to {
                opacity: 1;
                transform: translateY(0) scale(1);
            }
        }
    `;

    document.head.appendChild(estilosModal);

    const modal = document.createElement("div");
    modal.className = "modal-fondo";

    modal.innerHTML = `
        <div class="modal-caja">
            <div class="modal-icono">⚠️</div>
            <h2>Confirmar eliminación</h2>
            <p>
                ¿Seguro que quieres eliminar este registro?
                Esta acción no se puede deshacer.
            </p>

            <div class="modal-botones">
                <button class="modal-btn modal-btn-cancelar" type="button">
                    Cancelar
                </button>

                <button class="modal-btn modal-btn-eliminar" type="button">
                    Sí, eliminar
                </button>
            </div>
        </div>
    `;

    document.body.appendChild(modal);

    const botonCancelar = modal.querySelector(".modal-btn-cancelar");
    const botonEliminar = modal.querySelector(".modal-btn-eliminar");

    let enlacePendienteDeEliminar = null;

    const enlacesEliminar = document.querySelectorAll('a[href*="/eliminar/"]');

    enlacesEliminar.forEach(function (enlace) {
        enlace.addEventListener("click", function (evento) {
            evento.preventDefault();

            enlacePendienteDeEliminar = enlace.href;
            modal.classList.add("activo");
        });
    });

    botonCancelar.addEventListener("click", function () {
        enlacePendienteDeEliminar = null;
        modal.classList.remove("activo");
    });

    botonEliminar.addEventListener("click", function () {
        if (enlacePendienteDeEliminar !== null) {
            window.location.href = enlacePendienteDeEliminar;
        }
    });

    modal.addEventListener("click", function (evento) {
        if (evento.target === modal) {
            enlacePendienteDeEliminar = null;
            modal.classList.remove("activo");
        }
    });


    

    const formularios = document.querySelectorAll("form");

    formularios.forEach(function (formulario) {
        formulario.addEventListener("submit", function (evento) {
            const campos = formulario.querySelectorAll("input[required]");
            let formularioValido = true;

            campos.forEach(function (campo) {
                if (campo.value.trim() === "") {
                    formularioValido = false;
                    campo.style.borderColor = "#dc2626";
                    campo.style.boxShadow = "0 0 0 3px rgba(220, 38, 38, 0.18)";
                } else {
                    campo.style.borderColor = "#cbd5e1";
                    campo.style.boxShadow = "none";
                }
            });

            if (!formularioValido) {
                evento.preventDefault();
                alert("Por favor, rellena todos los campos obligatorios correctamente.");
            }
        });
    });


   

    const bloquesAnimados = document.querySelectorAll(".card, .form-card, .hero");

    bloquesAnimados.forEach(function (bloque, indice) {
        bloque.style.opacity = "0";
        bloque.style.transform = "translateY(12px)";

        setTimeout(function () {
            bloque.style.transition = "opacity 0.35s ease, transform 0.35s ease";
            bloque.style.opacity = "1";
            bloque.style.transform = "translateY(0)";

            setTimeout(function () {
                bloque.style.opacity = "";
                bloque.style.transform = "";
                bloque.style.transition = "";
            }, 450);

        }, indice * 80);
    });


   

    const tarjetasPortada = document.querySelectorAll(".menu-card");

    tarjetasPortada.forEach(function (tarjeta, indice) {

        // Entrada suave solo con opacidad
        tarjeta.style.opacity = "0";
        tarjeta.style.transition = "opacity 0.35s ease, transform 0.22s ease, box-shadow 0.22s ease";

        setTimeout(function () {
            tarjeta.style.opacity = "1";
        }, indice * 120);

        // Movimiento al pasar el ratón
        tarjeta.addEventListener("mouseenter", function () {
            tarjeta.style.transform = "translateY(-8px)";
            tarjeta.style.boxShadow = "0 16px 34px rgba(0, 0, 0, 0.32)";
        });

        tarjeta.addEventListener("mouseleave", function () {
            tarjeta.style.transform = "translateY(0)";
            tarjeta.style.boxShadow = "0 8px 24px rgba(0, 0, 0, 0.20)";
        });
    });
});