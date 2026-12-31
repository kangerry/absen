<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\DB;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        $driver = DB::getDriverName();

        if ($driver === 'mysql') {
            DB::statement("ALTER TABLE employee_schedules MODIFY COLUMN status ENUM('workday', 'off', 'study_assignment', 'wfa') DEFAULT 'workday'");
        } elseif ($driver === 'pgsql') {
            DB::statement('ALTER TABLE employee_schedules DROP CONSTRAINT IF EXISTS employee_schedules_status_check');
            DB::statement("ALTER TABLE employee_schedules ALTER COLUMN status TYPE VARCHAR(50)");
            DB::statement("ALTER TABLE employee_schedules ALTER COLUMN status SET DEFAULT 'workday'");
            DB::statement("ALTER TABLE employee_schedules ADD CONSTRAINT employee_schedules_status_check CHECK (status IN ('workday', 'off', 'study_assignment', 'wfa'))");
        } else {
            Schema::table('employee_schedules', function (Blueprint $table) {
                $table->string('status')->default('workday')->change();
            });
        }
    }

    public function down(): void
    {
        $driver = DB::getDriverName();

        if ($driver === 'mysql') {
            DB::statement("ALTER TABLE employee_schedules MODIFY COLUMN status ENUM('workday', 'off', 'study_assignment') DEFAULT 'workday'");
        } elseif ($driver === 'pgsql') {
            DB::statement('ALTER TABLE employee_schedules DROP CONSTRAINT IF EXISTS employee_schedules_status_check');
            DB::statement("ALTER TABLE employee_schedules ADD CONSTRAINT employee_schedules_status_check CHECK (status IN ('workday', 'off', 'study_assignment'))");
        } else {
            Schema::table('employee_schedules', function (Blueprint $table) {
                $table->enum('status', ['workday', 'off', 'study_assignment'])->default('workday')->change();
            });
        }
    }
};

