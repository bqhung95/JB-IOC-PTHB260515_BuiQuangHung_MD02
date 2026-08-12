create database db_library_management;
create schema lim;
create table lim.borrow_cards(
    card_id serial primary key,
    book_title varchar(150) not null,
    borrower_name varchar(100) not null,
    borrow_date timestamp not null,
    return_deadline timestamp not null,
    quantity int not null,
    status varchar(30) not null
);

create or replace function lim.show_borrow_card()
returns table(
        card_id int,
        book_title varchar(150),
        borrower_name varchar(100),
        borrow_date timestamp,
        return_deadline timestamp,
        quantity int,
        status varchar(30)
)
language plpgsql as
$$
   begin
       return query select * from lim.borrow_cards order by card_id ASC;
   end;
$$;

drop function lim.show_borrow_card();



create or replace procedure lim.add_borrow_card(
    p_book_title varchar(150),
    p_borrower_name varchar(100),
    p_borrow_date timestamp,
    p_return_deadline timestamp,
    p_quantity int,
    p_status varchar(30)
)language plpgsql as
$$
   begin
       insert into lim.borrow_cards(book_title, borrower_name, borrow_date, return_deadline, quantity, status)
       values (p_book_title,p_borrower_name,p_borrow_date,p_return_deadline,p_quantity,p_status);
    end;
$$;


create or replace function lim.search_borrow_card_by_borrower_name(p_borrower_name varchar(100))
returns table(
     card_id int,
     book_title varchar(150),
     borrower_name varchar(100),
     borrow_date timestamp,
     return_deadline timestamp,
     quantity int,
     status varchar(30)
)language plpgsql as
$$
   begin
       return query select * from lim.borrow_cards b
       where b.borrower_name = p_borrower_name
       order by b.card_id;
   end;
$$;



create or replace procedure lim.update_borrow_card_by_card_id(
    p_card_id int,
    p_book_title varchar(150),
    p_borrower_name varchar(100),
    p_borrow_date timestamp,
    p_return_deadline timestamp,
    p_quantity int,
    p_status varchar(30)
)
language plpgsql as
$$
   begin
       update lim.borrow_cards
       set book_title = p_book_title,
           borrower_name = p_borrower_name,
           borrow_date = p_borrow_date,
           return_deadline = p_return_deadline,
           quantity = p_quantity,
           status = p_status
       where card_id = p_card_id;
       if not found then
           raise exception 'Không tìm thấy phiếu mượn với ID: %',p_card_id;
       end if;

   end;
$$;

create or replace procedure lim.delete_borrow_card(p_card_id int)
language plpgsql as
$$
   begin
       delete from lim.borrow_cards where card_id = p_card_id;

       if not found then
           raise exception 'Không tìm thấy phiếu mượn với ID: %', p_card_id;
       end if;
   end;
$$;


create or replace function lim.searh_borrow_card_by_book_title(p_book_title varchar(150))
returns setof lim.borrow_cards
language plpgsql as
$$
   begin
       select * from lim.borrow_cards b
       where b.book_title ilike '%'|| p_book_title || '%';
   end;
$$;



