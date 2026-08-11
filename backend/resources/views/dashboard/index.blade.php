@extends('layouts.app')

@section('content')
<style>
    .thesis-hero {
        position: relative;
        overflow: hidden;
        min-height: calc(100vh - 104px);
        border-radius: 24px;
        background:
            radial-gradient(circle at 85% 15%, rgba(255, 255, 255, .2), transparent 24%),
            linear-gradient(135deg, #073b78 0%, #0d6efd 55%, #4fa3ff 100%);
        box-shadow: 0 24px 60px rgba(13, 80, 160, .22);
    }
    .thesis-hero::before,
    .thesis-hero::after {
        content: '';
        position: absolute;
        border-radius: 50%;
        background: rgba(255, 255, 255, .08);
    }
    .thesis-hero::before {
        width: 360px;
        height: 360px;
        right: -150px;
        bottom: -180px;
    }
    .thesis-hero::after {
        width: 180px;
        height: 180px;
        left: -80px;
        top: -80px;
    }
    .thesis-content {
        position: relative;
        z-index: 1;
    }
    .thesis-label {
        display: inline-flex;
        align-items: center;
        gap: .55rem;
        padding: .55rem 1rem;
        border: 1px solid rgba(255, 255, 255, .3);
        border-radius: 999px;
        background: rgba(255, 255, 255, .13);
        color: #fff;
        font-size: .82rem;
        font-weight: 700;
        letter-spacing: .08em;
        text-transform: uppercase;
        backdrop-filter: blur(8px);
    }
    .thesis-title {
        max-width: 720px;
        color: #fff;
        font-size: clamp(2.25rem, 5vw, 4.6rem);
        font-weight: 800;
        line-height: 1.02;
        letter-spacing: -.04em;
    }
    .thesis-name {
        color: #d9ebff;
        font-size: clamp(1.25rem, 2.4vw, 2rem);
        font-weight: 600;
    }
    .thesis-topic {
        max-width: 760px;
        color: rgba(255, 255, 255, .86);
        font-size: clamp(1rem, 1.6vw, 1.25rem);
        line-height: 1.65;
    }
    .portrait-frame {
        width: min(100%, 350px);
        padding: 10px;
        margin-inline: auto;
        border-radius: 28px;
        background: rgba(255, 255, 255, .2);
        box-shadow: 0 24px 55px rgba(2, 24, 58, .35);
        backdrop-filter: blur(10px);
    }
    .portrait-frame img {
        display: block;
        width: 100%;
        aspect-ratio: 375 / 666;
        border-radius: 20px;
        object-fit: cover;
        object-position: center top;
    }
    @media (max-width: 767.98px) {
        .thesis-hero {
            min-height: auto;
            border-radius: 18px;
        }
        .portrait-frame {
            width: min(78vw, 310px);
        }
    }
</style>

<section class="thesis-hero d-flex align-items-center">
    <div class="container-fluid thesis-content px-4 px-lg-5 py-5">
        <div class="row align-items-center g-5">
            <div class="col-lg-7 order-2 order-lg-1 text-center text-lg-start">
                <span class="thesis-label mb-4">Bawaslu Kabupaten Majalengka</span>
                <h1 class="thesis-title mb-3">Sidang Skripsi S1 Universitas Bina Sarana Informatika</h1>
                <div class="thesis-name mb-4">Nasywa Putri Khairani</div>
                <p class="thesis-topic mb-0">
                    Sistem Informasi Absensi dan Monitoring WFH pada Bawaslu Kabupaten Majalengka
                </p>
            </div>
            <div class="col-lg-5 order-1 order-lg-2">
                <div class="portrait-frame">
                    <img
                        src="{{ asset('assets/dashboard/sidang-tugas-akhir-nasywa.jpg') }}"
                        alt="Foto Nasywa Putri Khairani"
                    >
                </div>
            </div>
        </div>
    </div>
</section>
@endsection
