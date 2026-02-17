000100*01  ADDRESS-RECORD.
000200******************************************************************00060002
000300*                                                                *00070002
000400*                    M O D I F I C A T I O N S                   *00080002
000500*                   ___________________________                  *00090002
000600*                                                                *00100002
000700*    ID        DATE     PGRM              DESCRIPTION            *00110002
000800* XXXXXX    XXXXXXXXXX  XXXX   XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX   *00120002
000900* BASE      03/18/2002 Z000807 INITIAL                           *00130002
000910* V-C546 CT08422 4/04  CORRECT ADDRESS TYPES                     * V-C546
001000*                                                                *00140002
      * 104698    09/10/2010  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
001100******************************************************************00150002
001200     05  ADDRESS-REC-KEY.
001360         10  COMPANY-CODE                PIC XXX.
001400         10  ADDRESS-ID                  PIC X(10).
001500         10  AGENCY-NUM REDEFINES ADDRESS-ID.
001600             15  ADDR-SPACE              PIC X(4).
001700             15  TEST-ADDR-AGENCY        PIC X(6).
001800         10  RECORD-TYPE                 PIC 9(2).
001810            88  VALID-REC-TYPE         VALUE 1,2.
001900             88  PRODUCER-REC           VALUE 1.
002000             88  OFFICE-REC             VALUE 2.
002100         10  ADDRESS-TYPE                PIC 9(2).
002110            88  VALID-ADDRESS-TYPE     VALUE 01 THRU 99.
002200             88  PRIMARY-ADDR           VALUE 1.
002300             88  ALTERNATE-ADDR         VALUE 2.
002400             88  BUSINESS-ADDR          VALUE 3.
002500             88  CHECK-ADDR             VALUE 4.
002600*            88  1099-ADDR              VALUE 5.                   V-C546
002700*            88  EXPRESS-ADDR           VALUE 6.                   V-C546
002800*            88  MAILING-ADDR           VALUE 7.                   V-C546
002900*            88  OFFICE-ADDR            VALUE 8.                   V-C546
003000*            88  PARCEL-OVRNIT-ADDR     VALUE 9.                   V-C546
003100*            88  RESIDENCE-ADDR         VALUE 10.                  V-C546
003200*            88  SHIPPING-ADDR          VALUE 11.                  V-C546
003300*            88  STATEMENT-ADDR         VALUE 12.                  V-C546
003400*            88  STREET-ADDR            VALUE 13.                  V-C546
003500*            88  PAYEE-ADDR             VALUE 14.                  V-C546
003600*            88  FUTURE-ADDR            VALUE 15.                  V-C546
003700*            88  FUTURE-ADDR            VALUE 16.                  V-C546
003710             88  AGENCY-ADDR            VALUE 5.                   V-C546
003720             88  DELIVERY-ADDR          VALUE 6.                   V-C546
003730             88  EXPRESS-ADDR           VALUE 7.                   V-C546
003740             88  MAILING-ADDR           VALUE 8.                   V-C546
003750             88  OFFICE-ADDR            VALUE 9.                   V-C546
003760             88  PARCEL-OVRNIT-ADDR     VALUE 10.                  V-C546
003770             88  RESIDENCE-ADDR         VALUE 11.                  V-C546
003780             88  SATELLITE-ADDR         VALUE 12.                  V-C546
003790             88  SHIPPING-ADDR          VALUE 13.                  V-C546
003791             88  STATEMENT-ADDR         VALUE 14.                  V-C546
003792             88  STREET-ADDR            VALUE 15.                  V-C546
003793             88  PAYYE-ADDR             VALUE 16.                  V-C546
003800             88  FUTURE-ADDR            VALUE 17.
003900             88  FUTURE-ADDR            VALUE 18.
004000             88  FUTURE-ADDR            VALUE 19.
004100             88  FUTURE-ADDR            VALUE 20.
               10 ADDRESS-TYPE-R REDEFINES ADDRESS-TYPE PIC X(2).
004200     05  ADDRESS-AREA.
004300         10  ADDRESS-LINE-1              PIC X(35).
004400         10  ADDRESS-LINE-2              PIC X(35).
004500         10  ADDRESS-LINE-3              PIC X(35).
004600         10  ADDRESS-LINE-4              PIC X(35).
004700         10  ADDRESS-LINE-5              PIC X(35).
004800         10  CITY-STATE  REDEFINES ADDRESS-LINE-5.
004900             15  CITY-CODE               PIC X(30).
005000             15  STATE-CODE              PIC X(3).
005100             15  FILLER                  PIC X(2).
005200         10  ZIP-POSTAL-CODE             PIC X(15).
005300         10  ZIP-CODE-CANADA-CHECK       REDEFINES
005400                                         ZIP-POSTAL-CODE.
005500             15  ZIP-CODE-SEGMENT-1      PIC XX.
005600                 88  CANADA-CODE         VALUE '##'.
005700             15  ZIP-CODE-SEGMENT-2      PIC X(7).
005800             15  ZIP-CODE-SEGMENT-3      PIC X(6).
005900         10  COUNTRY-CODE                PIC XX.
005910            88  VALID-COUNTRY-CODE    VALUE 'US','CN','OC'.
006000             88  UNITED-STATES           VALUE 'US'.
006100             88  CANADA                  VALUE 'CN'.
006200             88  OTHER-COUNTRY           VALUE 'OC'.
006300     05  PHYSICAL-REFER                  PIC X(1).
006400     05  EFFECTIVE-DATE                  PIC X(8).
006500     05  LAST-CHG-OPERATOR               PIC X(8).
006600     05  LAST-CHG-DATE                   PIC X(8).
006700     05  REFER-ADDRESS-INFO.
006800         10  REFER-COMP-CODE             PIC X(3).
006900         10  REFER-ADDRESS-ID            PIC X(10).
007000         10  REFER-AGENCY REDEFINES REFER-ADDRESS-ID.
007100             15  REF-ADDR-SPACE          PIC X(4).
007200             15  REF-ADDR-AGENCY         PIC X(6).
007300         10  REFER-RECORD-TYPE           PIC 9(2).
007310            88  VALID-REF-RECORD-TYPE VALUE 1,2.
007400             88  PRODUCER-REC           VALUE 1.
007500             88  OFFICE-REC             VALUE 2.
			   10 REFER-RECORD-TYPE-R REDEFINES 
			      REFER-RECORD-TYPE PIC X(2).
007600         10  REFER-ADDRESS-TYPE          PIC 9(2).
007800            88  VALID-REF-ADD-TYPE     VALUE 01 THRU 99.
007900     05  TIME-STAMP                      PIC X(26).               ENH1.5
      *** SHK *** 09/10/2010 ************************ START ***********   104698
           05  DO-NOT-MAIL                     PIC X.                     104698
      *** SHK *** 09/10/2010 ************************ END   ***********   104698
